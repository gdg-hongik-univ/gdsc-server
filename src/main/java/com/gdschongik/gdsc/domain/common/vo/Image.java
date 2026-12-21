package com.gdschongik.gdsc.domain.common.vo;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;

import com.gdschongik.gdsc.global.exception.CustomException;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Embeddable
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public final class Image {

    private String objectKey;

    @Builder(access = AccessLevel.PRIVATE)
    private Image(String objectKey) {
        this.objectKey = objectKey;
    }

    public static Image from(ObjectKey objectKey) {
        validateObjectKeyNotNull(objectKey);
        return Image.builder().objectKey(objectKey.value()).build();
    }

    public ObjectKey getObjectKey() {
        return new ObjectKey(objectKey);
    }

    private static void validateObjectKeyNotNull(ObjectKey objectKey) {
        if (objectKey == null) {
            throw new CustomException(STORAGE_INVALID_OBJECT_KEY);
        }
    }
}
