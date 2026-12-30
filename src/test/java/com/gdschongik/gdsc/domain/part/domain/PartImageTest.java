package com.gdschongik.gdsc.domain.part.domain;

import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.ImageStatus;
import com.gdschongik.gdsc.helper.FixtureHelper;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class PartImageTest {

    FixtureHelper fixtureHelper = new FixtureHelper();

    @Nested
    class 파트에_연결할때 {

        @Test
        void 완료_상태로_변경된다() {
            // given
            Part part = fixtureHelper.createPart(1L);
            PartImage partImage = PartImage.createPending(ObjectKey.from(PART_IMAGE_OBJECT_KEY));

            // when
            partImage.connect(part);

            // then
            assertThat(partImage)
                    .extracting(PartImage::getStatus, PartImage::getPart)
                    .containsExactly(ImageStatus.COMPLETED, part);
            assertThat(part.getImages()).containsExactly(partImage);
        }
    }
}
