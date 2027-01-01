package com.gdschongik.gdsc.domain.projecttrack.application;

import static com.gdschongik.gdsc.global.common.constant.StorageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestProjectTrackConstant.*;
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
import com.gdschongik.gdsc.domain.projecttrack.dao.ProjectTrackRepository;
import com.gdschongik.gdsc.domain.projecttrack.domain.ProjectImage;
import com.gdschongik.gdsc.domain.projecttrack.dto.request.ProjectTrackCreateRequest;
import com.gdschongik.gdsc.global.exception.CustomException;
import com.gdschongik.gdsc.helper.IntegrationTest;
import com.gdschongik.gdsc.infra.storage.dto.PresignedUrlDto;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class ProjectTrackServiceTest extends IntegrationTest {

    @Autowired
    private ProjectTrackService projectTrackService;

    @Autowired
    private ProjectTrackRepository projectTrackRepository;

    @Autowired
    private ImageRepository imageRepository;

    @Nested
    class 프로젝트_트랙_생성할때 {

        @Test
        void 성공한다() {
            // given
            Member member = createAdminMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new ProjectTrackCreateRequest(
                    PROJECT_TRACK_SEMESTER,
                    PROJECT_TRACK_LEAD_NAME,
                    PROJECT_TRACK_MENTOR_NAMES,
                    List.of(new ProjectTrackCreateRequest.CourseItem(
                            COURSE_EVENT_NAME, COURSE_PROCEEDING_TYPE, COURSE_DESCRIPTION, COURSE_TYPE)),
                    List.of(new ProjectTrackCreateRequest.ProjectItem(
                            PROJECT_NAME,
                            PROJECT_TEAM_NAME,
                            PROJECT_DESCRIPTION,
                            PROJECT_THUMBNAIL_URL,
                            PROJECT_MEMBER_NAMES,
                            PROJECT_FE_LINK,
                            PROJECT_BE_LINK,
                            PROJECT_AI_LINK)));

            // when
            projectTrackService.createProjectTrack(request);

            // then
            // todo : findFetchById 구현 후 코스 및 프로젝트 생성 여부 확인 추가
            assertThat(projectTrackRepository.findAll()).hasSize(1);
        }

        @Test
        void 어드민이_아니라면_실패한다() {
            // given
            Member member = createAssociateMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new ProjectTrackCreateRequest(
                    PROJECT_TRACK_SEMESTER,
                    PROJECT_TRACK_LEAD_NAME,
                    PROJECT_TRACK_MENTOR_NAMES,
                    List.of(new ProjectTrackCreateRequest.CourseItem(
                            COURSE_EVENT_NAME, COURSE_PROCEEDING_TYPE, COURSE_DESCRIPTION, COURSE_TYPE)),
                    List.of(new ProjectTrackCreateRequest.ProjectItem(
                            PROJECT_NAME,
                            PROJECT_TEAM_NAME,
                            PROJECT_DESCRIPTION,
                            PROJECT_THUMBNAIL_URL,
                            PROJECT_MEMBER_NAMES,
                            PROJECT_FE_LINK,
                            PROJECT_BE_LINK,
                            PROJECT_AI_LINK)));

            // when & then
            assertThatThrownBy(() -> projectTrackService.createProjectTrack(request))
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
            ImageUploadUrlResponse response = projectTrackService.createProjectImageUploadUrl(request);

            // then
            List<Image> images = imageRepository.findAll();
            assertThat(images).hasSize(1);

            Image image = images.get(0);
            assertThat(image).isInstanceOf(ProjectImage.class);
            assertThat(image.getStatus()).isEqualTo(ImageStatus.PENDING);
            assertThat(image.getObjectKey().getValue())
                    .startsWith(PROJECT_OBJECT_KEY_PREFIX + OBJECT_KEY_DELIMITER)
                    .isEqualTo(response.upload().objectKey());
        }

        @Test
        void 어드민이_아니라면_실패한다() {
            // given
            Member member = createAssociateMember();
            logoutAndReloginAs(member.getId(), member.getRole());

            var request = new ImageUploadUrlRequest(IMAGE_CONTENT_TYPE);

            // when & then
            assertThatThrownBy(() -> projectTrackService.createProjectImageUploadUrl(request))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(INVALID_ROLE.getMessage());
        }
    }
}
