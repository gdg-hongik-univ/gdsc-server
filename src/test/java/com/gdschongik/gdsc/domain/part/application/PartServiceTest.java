package com.gdschongik.gdsc.domain.part.application;

import static com.gdschongik.gdsc.global.common.constant.TestPartConstant.*;
import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.Image;
import com.gdschongik.gdsc.domain.image.domain.ImageStatus;
import com.gdschongik.gdsc.domain.member.domain.Member;
import com.gdschongik.gdsc.domain.part.dao.PartRepository;
import com.gdschongik.gdsc.domain.part.domain.Part;
import com.gdschongik.gdsc.domain.part.dto.request.PartCreateRequest;
import com.gdschongik.gdsc.domain.part.dto.response.PartResponse;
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

    @Nested
    class 파트_생성할때 {

        @Test
        @Transactional
        void 성공한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());
            createPendingImage(PART_THUMBNAIL_OBJECT_KEY);

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_OBJECT_KEY,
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
            assertThat(part.getThumbnail())
                    .extracting(Image::getObjectKey, Image::getStatus)
                    .containsExactly(ObjectKey.from(PART_THUMBNAIL_OBJECT_KEY), ImageStatus.COMPLETED);
        }

        @Test
        void 어드민이_아니라면_실패한다() {
            // given
            Member member = createAssociateMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_OBJECT_KEY,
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

        @Test
        void 썸네일_이미지가_존재하지_않으면_실패한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_OBJECT_KEY,
                    PART_LEAD_NAME,
                    PART_INTRODUCTIONS,
                    PART_RECOMMENDATIONS,
                    List.of(new PartCreateRequest.Item(
                            PART_SESSION_TITLE, PART_SESSION_DESCRIPTION, PART_SESSION_IS_HIGHLIGHTED)));

            // when & then
            assertThatThrownBy(() -> partService.createPart(request))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(IMAGE_NOT_FOUND.getMessage());
        }

        @Test
        void 이미_사용_중인_썸네일_이미지면_실패한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());
            Image image = createPendingImage(PART_THUMBNAIL_OBJECT_KEY);
            image.complete();
            imageRepository.save(image);

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_OBJECT_KEY,
                    PART_LEAD_NAME,
                    PART_INTRODUCTIONS,
                    PART_RECOMMENDATIONS,
                    List.of(new PartCreateRequest.Item(
                            PART_SESSION_TITLE, PART_SESSION_DESCRIPTION, PART_SESSION_IS_HIGHLIGHTED)));

            // when & then
            assertThatThrownBy(() -> partService.createPart(request))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(IMAGE_ALREADY_COMPLETED.getMessage());
        }
    }

    @Nested
    class 학기별_파트_조회할때 {

        @Test
        void 썸네일_다운로드_URL을_발급해_응답한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());
            createPendingImage(PART_THUMBNAIL_OBJECT_KEY);

            var request = new PartCreateRequest(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_OBJECT_KEY,
                    PART_LEAD_NAME,
                    PART_INTRODUCTIONS,
                    PART_RECOMMENDATIONS,
                    List.of(new PartCreateRequest.Item(
                            PART_SESSION_TITLE, PART_SESSION_DESCRIPTION, PART_SESSION_IS_HIGHLIGHTED)));
            partService.createPart(request);

            var download = new PresignedUrlDto(
                    PART_THUMBNAIL_OBJECT_KEY, PART_THUMBNAIL_DOWNLOAD_URL, "GET", Instant.now(), Map.of());
            when(r2StorageClient.generateDownloadUrl(ObjectKey.from(PART_THUMBNAIL_OBJECT_KEY)))
                    .thenReturn(download);

            // when
            List<PartResponse> responses =
                    partService.getAllPartsBySemester(PART_SEMESTER.getAcademicYear(), PART_SEMESTER.getSemesterType());

            // then
            assertThat(responses).extracting(PartResponse::thumbnailUrl).containsExactly(PART_THUMBNAIL_DOWNLOAD_URL);
        }
    }
}
