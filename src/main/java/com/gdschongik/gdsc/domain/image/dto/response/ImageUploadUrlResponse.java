package com.gdschongik.gdsc.domain.image.dto.response;

import com.gdschongik.gdsc.infra.storage.dto.PresignedUrlDto;

public record ImageUploadUrlResponse(PresignedUrlDto upload) {

    public static ImageUploadUrlResponse from(PresignedUrlDto upload) {
        return new ImageUploadUrlResponse(upload);
    }
}
