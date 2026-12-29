package com.gdschongik.gdsc.domain.projecttrack.domain;

import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestProjectTrackConstant.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.ImageStatus;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ProjectImageTest {

    @Nested
    class 프로젝트에_연결할때 {

        @Test
        void 완료_상태로_변경된다() {
            // given
            ProjectTrack projectTrack =
                    ProjectTrack.create(PROJECT_TRACK_SEMESTER, PROJECT_TRACK_LEAD_NAME, PROJECT_TRACK_MENTOR_NAMES);
            Project project = Project.create(
                    1,
                    PROJECT_NAME,
                    PROJECT_TEAM_NAME,
                    PROJECT_DESCRIPTION,
                    PROJECT_THUMBNAIL_URL,
                    PROJECT_MEMBER_NAMES,
                    PROJECT_FE_LINK,
                    PROJECT_BE_LINK,
                    PROJECT_AI_LINK,
                    projectTrack);
            ProjectImage projectImage = ProjectImage.createPending(ObjectKey.from(PROJECT_IMAGE_OBJECT_KEY));

            // when
            projectImage.connect(project);

            // then
            assertThat(projectImage)
                    .extracting(ProjectImage::getStatus, ProjectImage::getProject)
                    .containsExactly(ImageStatus.COMPLETED, project);
            assertThat(project.getImages()).containsExactly(projectImage);
        }
    }
}
