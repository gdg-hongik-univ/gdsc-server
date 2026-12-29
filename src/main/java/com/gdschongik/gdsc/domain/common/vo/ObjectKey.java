package com.gdschongik.gdsc.domain.common.vo;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;

import com.gdschongik.gdsc.global.exception.CustomException;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Embeddable
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public final class ObjectKey {

    private String value;

    @Builder(access = AccessLevel.PRIVATE)
    private ObjectKey(String value) {
        this.value = value;
    }

    public static ObjectKey from(String value) {
        validateValueNotBlank(value);
        return ObjectKey.builder().value(value).build();
    }

    private static void validateValueNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new CustomException(STORAGE_INVALID_OBJECT_KEY);
        }
    }
}
