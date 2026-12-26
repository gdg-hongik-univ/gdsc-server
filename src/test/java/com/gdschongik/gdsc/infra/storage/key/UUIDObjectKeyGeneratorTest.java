package com.gdschongik.gdsc.infra.storage.key;

import static com.gdschongik.gdsc.global.exception.ErrorCode.STORAGE_INVALID_PATH;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.global.exception.CustomException;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class UUIDObjectKeyGeneratorTest {

    private final ObjectKeyGenerator objectKeyGenerator = new UUIDObjectKeyGenerator();

    @ParameterizedTest
    @ValueSource(strings = {"member", "study"})
    void 접두사와_UUID로_객체_키를_생성한다(String prefix) {
        // when
        String key = objectKeyGenerator.generate(prefix).getValue();

        // then
        String expectedPrefix = prefix + "/";
        assertThat(key).startsWith(expectedPrefix);
        String suffix = key.substring(expectedPrefix.length());
        assertThat(UUID.fromString(suffix).toString()).isEqualTo(suffix);
    }

    @Test
    void null_접두사는_거부한다() {
        // when & then
        assertThatThrownBy(() -> objectKeyGenerator.generate(null))
                .isInstanceOfSatisfying(CustomException.class, exception -> assertThat(exception.getErrorCode())
                        .isEqualTo(STORAGE_INVALID_PATH));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "member/", "member/avatar"})
    void 비어있거나_슬래시가_포함된_접두사는_거부한다(String prefix) {
        // when & then
        assertThatThrownBy(() -> objectKeyGenerator.generate(prefix))
                .isInstanceOfSatisfying(CustomException.class, exception -> assertThat(exception.getErrorCode())
                        .isEqualTo(STORAGE_INVALID_PATH));
    }
}
