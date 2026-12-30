package com.gdschongik.gdsc.domain.projecttrack.domain;

import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.ImageStatus;
import com.gdschongik.gdsc.helper.FixtureHelper;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ProjectImageTest {

    FixtureHelper fixtureHelper = new FixtureHelper();

    @Nested
    class 프로젝트에_연결할때 {

        @Test
        void 완료_상태로_변경된다() {
            // given
            Project project = fixtureHelper.createProject(1L);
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
