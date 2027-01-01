package com.gdschongik.gdsc.domain.image.dto.response;

import com.gdschongik.gdsc.infra.storage.dto.PresignedUrlDto;

public record ImageUploadUrlResponse(PresignedUrlDto upload) {

    public static ImageUploadUrlResponse of(PresignedUrlDto upload) {
        return new ImageUploadUrlResponse(upload);
    }
}
