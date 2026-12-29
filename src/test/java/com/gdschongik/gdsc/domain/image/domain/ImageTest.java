package com.gdschongik.gdsc.domain.image.domain;

import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static com.gdschongik.gdsc.global.common.constant.TestPartConstant.*;
import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.part.domain.Part;
import com.gdschongik.gdsc.domain.part.domain.PartImage;
import com.gdschongik.gdsc.global.exception.CustomException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ImageTest {

    private Part createPart() {
        return Part.create(
                PART_SEMESTER, PART_TYPE, PART_THUMBNAIL_URL, PART_LEAD_NAME, PART_INTRODUCTIONS, PART_RECOMMENDATIONS);
    }

    @Nested
    class 이미지_생성할때 {

        @Test
        void object_key가_null이면_실패한다() {
            // when & then
            assertThatThrownBy(() -> PartImage.createPending(null))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(STORAGE_INVALID_OBJECT_KEY.getMessage());
        }
    }

    @Nested
    class 이미지_연결할때 {

        @Test
        void 이미_연결된_이미지면_실패한다() {
            // given
            Part part = createPart();
            Part otherPart = createPart();
            PartImage image = PartImage.createPending(ObjectKey.from(PART_IMAGE_OBJECT_KEY));
            image.connect(part);

            // when & then
            assertThatThrownBy(() -> image.connect(otherPart))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(IMAGE_ALREADY_COMPLETED.getMessage());
            assertThat(image.getPart()).isEqualTo(part);
        }
    }
}
