package com.gdschongik.gdsc.domain.projecttrack.application;

import static com.gdschongik.gdsc.global.common.constant.TestProjectTrackConstant.*;
import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.member.domain.Member;
import com.gdschongik.gdsc.domain.projecttrack.dao.ProjectTrackRepository;
import com.gdschongik.gdsc.domain.projecttrack.dto.request.ProjectTrackCreateRequest;
import com.gdschongik.gdsc.global.exception.CustomException;
import com.gdschongik.gdsc.helper.IntegrationTest;
import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class ProjectTrackServiceTest extends IntegrationTest {

    @Autowired
    private ProjectTrackService projectTrackService;

    @Autowired
    private ProjectTrackRepository projectTrackRepository;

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
}
