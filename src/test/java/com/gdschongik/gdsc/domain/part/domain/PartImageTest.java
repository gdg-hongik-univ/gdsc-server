package com.gdschongik.gdsc.domain.part.domain;

import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestPartConstant.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.ImageStatus;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class PartImageTest {

    @Nested
    class 파트에_연결할때 {

        @Test
        void 완료_상태로_변경된다() {
            // given
            Part part = Part.create(
                    PART_SEMESTER,
                    PART_TYPE,
                    PART_THUMBNAIL_URL,
                    PART_LEAD_NAME,
                    PART_INTRODUCTIONS,
                    PART_RECOMMENDATIONS);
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
