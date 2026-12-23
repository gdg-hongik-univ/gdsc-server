package com.gdschongik.gdsc.domain.image.domain;

import static com.gdschongik.gdsc.global.common.constant.TestImageConstant.*;
import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.global.exception.CustomException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ImageTest {

    @Nested
    class 이미지_생성할때 {

        @Test
        void 대기_상태로_생성된다() {
            // given
            ObjectKey objectKey = ObjectKey.from(IMAGE_OBJECT_KEY);

            // when
            Image image = Image.createPending(objectKey);

            // then
            assertThat(image)
                    .extracting(Image::getStatus, Image::getObjectKey)
                    .containsExactly(ImageStatus.PENDING, objectKey);
        }

        @Test
        void object_key가_null이면_실패한다() {
            // when & then
            assertThatThrownBy(() -> Image.createPending(null))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(STORAGE_INVALID_OBJECT_KEY.getMessage());
        }
    }

    @Nested
    class 이미지_완료_처리할때 {

        @Test
        void 성공한다() {
            // given
            Image image = Image.createPending(ObjectKey.from(IMAGE_OBJECT_KEY));

            // when
            image.complete();

            // then
            assertThat(image.getStatus()).isEqualTo(ImageStatus.COMPLETED);
        }

        @Test
        void 이미_완료된_이미지면_실패한다() {
            // given
            Image image = Image.createPending(ObjectKey.from(IMAGE_OBJECT_KEY));
            image.complete();

            // when & then
            assertThatThrownBy(image::complete)
                    .isInstanceOf(CustomException.class)
                    .hasMessage(IMAGE_ALREADY_COMPLETED.getMessage());
        }
    }
}
