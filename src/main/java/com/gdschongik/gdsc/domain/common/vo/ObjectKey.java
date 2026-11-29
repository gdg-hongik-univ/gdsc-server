package com.gdschongik.gdsc.domain.common.vo;

import static com.gdschongik.gdsc.global.exception.ErrorCode.STORAGE_INVALID_OBJECT_KEY;

import com.gdschongik.gdsc.global.exception.CustomException;

public record ObjectKey(String value) {

    public ObjectKey {
        if (value == null || value.isBlank()) {
            throw new CustomException(STORAGE_INVALID_OBJECT_KEY);
        }
    }
}
