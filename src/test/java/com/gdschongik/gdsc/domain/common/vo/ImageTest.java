package com.gdschongik.gdsc.domain.common.vo;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.global.exception.CustomException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ImageTest {

    @Nested
    class 이미지_생성할때 {

        @Test
        void object_key가_null이면_실패한다() {
            // when & then
            assertThatThrownBy(() -> Image.from(null))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(STORAGE_INVALID_OBJECT_KEY.getMessage());
        }
    }
}
