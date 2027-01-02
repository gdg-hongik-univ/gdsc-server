package com.gdschongik.gdsc.domain.image.application;

import com.gdschongik.gdsc.domain.image.dao.ImageRepository;
import com.gdschongik.gdsc.domain.image.domain.Image;
import com.gdschongik.gdsc.infra.storage.client.R2StorageClient;
import com.gdschongik.gdsc.infra.storage.dto.PresignedUrlDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ImageService {

    private final ImageRepository imageRepository;
    private final R2StorageClient r2StorageClient;

    @Transactional
    public PresignedUrlDto createUploadUrl(Image image, String contentType) {
        PresignedUrlDto upload = r2StorageClient.generateUploadUrl(image.getObjectKey(), contentType);
        imageRepository.save(image);

        return upload;
    }
}
