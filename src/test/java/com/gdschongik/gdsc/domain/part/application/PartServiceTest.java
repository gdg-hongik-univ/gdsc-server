package com.gdschongik.gdsc.domain.part.application;

import static com.gdschongik.gdsc.global.common.constant.StorageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestPartConstant.*;
import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.dao.ImageRepository;
import com.gdschongik.gdsc.domain.image.domain.Image;
import com.gdschongik.gdsc.domain.image.domain.ImageStatus;
import com.gdschongik.gdsc.domain.image.dto.request.ImageUploadUrlRequest;
import com.gdschongik.gdsc.domain.image.dto.response.ImageUploadUrlResponse;
import com.gdschongik.gdsc.domain.member.domain.Member;
import com.gdschongik.gdsc.domain.part.dao.PartRepository;
import com.gdschongik.gdsc.domain.part.domain.Part;
import com.gdschongik.gdsc.domain.part.domain.PartImage;
import com.gdschongik.gdsc.domain.part.dto.request.PartCreateRequest;
import com.gdschongik.gdsc.global.exception.CustomException;
import com.gdschongik.gdsc.helper.IntegrationTest;
import com.gdschongik.gdsc.infra.storage.dto.PresignedUrlDto;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

class PartServiceTest extends IntegrationTest {

    @Autowired
    private PartService partService;

    @Autowired
    private PartRepository partRepository;

    @Autowired
    private ImageRepository imageRepository;

    @Nested
    class 파트_생성할때 {

        @Test
        @Transactional
        void 성공한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_URL,
                    PART_LEAD_NAME,
                    PART_INTRODUCTIONS,
                    PART_RECOMMENDATIONS,
                    List.of(new PartCreateRequest.Item(
                            PART_SESSION_TITLE, PART_SESSION_DESCRIPTION, PART_SESSION_IS_HIGHLIGHTED)));

            // when
            partService.createPart(request);

            // then
            Optional<Part> optionalPart = partRepository.findById(1L);
            assertThat(optionalPart).isPresent();

            Part part = optionalPart.get();
            assertThat(part.getPartSessions()).hasSizeGreaterThan(0);
        }

        @Test
        void 어드민이_아니라면_실패한다() {
            // given
            Member member = createAssociateMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_URL,
                    PART_LEAD_NAME,
                    PART_INTRODUCTIONS,
                    PART_RECOMMENDATIONS,
                    List.of(new PartCreateRequest.Item(
                            PART_SESSION_TITLE, PART_SESSION_DESCRIPTION, PART_SESSION_IS_HIGHLIGHTED)));

            // when & then
            assertThatThrownBy(() -> partService.createPart(request))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(INVALID_ROLE.getMessage());
        }
    }

    @Nested
    class 이미지_업로드_URL_발급할때 {

        @Test
        void 이미지를_대기_상태로_저장한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            when(r2StorageClient.generateUploadUrl(any(ObjectKey.class), eq(IMAGE_CONTENT_TYPE)))
                    .thenAnswer(invocation -> {
                        ObjectKey objectKey = invocation.getArgument(0);
                        return new PresignedUrlDto(
                                objectKey.getValue(), IMAGE_UPLOAD_URL, "PUT", Instant.now(), Map.of());
                    });

            var request = new ImageUploadUrlRequest(IMAGE_CONTENT_TYPE);

            // when
            ImageUploadUrlResponse response = partService.createPartImageUploadUrl(request);

            // then
            List<Image> images = imageRepository.findAll();
            assertThat(images).hasSize(1);

            Image image = images.get(0);
            assertThat(image).isInstanceOf(PartImage.class);
            assertThat(image.getStatus()).isEqualTo(ImageStatus.PENDING);
            assertThat(image.getObjectKey().getValue())
                    .startsWith(PART_OBJECT_KEY_PREFIX + OBJECT_KEY_DELIMITER)
                    .isEqualTo(response.upload().objectKey());
        }

        @Test
        void 어드민이_아니라면_실패한다() {
            // given
            Member member = createAssociateMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new ImageUploadUrlRequest(IMAGE_CONTENT_TYPE);

            // when & then
            assertThatThrownBy(() -> partService.createPartImageUploadUrl(request))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(INVALID_ROLE.getMessage());
        }
    }
}
