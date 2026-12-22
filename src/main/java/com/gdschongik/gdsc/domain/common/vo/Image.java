package com.gdschongik.gdsc.domain.common.vo;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;

import com.gdschongik.gdsc.global.exception.CustomException;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Embeddable
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public final class Image {

    @Embedded
    private ObjectKey objectKey;

    @Builder(access = AccessLevel.PRIVATE)
    private Image(ObjectKey objectKey) {
        this.objectKey = objectKey;
    }

    public static Image from(ObjectKey objectKey) {
        validateObjectKeyNotNull(objectKey);
        return Image.builder().objectKey(objectKey).build();
    }

    private static void validateObjectKeyNotNull(ObjectKey objectKey) {
        if (objectKey == null) {
            throw new CustomException(STORAGE_INVALID_OBJECT_KEY);
        }
    }
}
