package com.gdschongik.gdsc.domain.image.application;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.dao.ImageRepository;
import com.gdschongik.gdsc.domain.image.domain.Image;
import com.gdschongik.gdsc.global.exception.CustomException;
import com.gdschongik.gdsc.infra.storage.client.R2StorageClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommonImageService {

    private final ImageRepository imageRepository;
    private final R2StorageClient r2StorageClient;

    /**
     * object key에 해당하는 이미지를 완료 처리하고 반환합니다.
     * 이미지를 연결할 엔티티의 저장과 함께 커밋되거나 롤백되도록, 호출하는 서비스의 트랜잭션 안에서 사용합니다.
     */
    @Transactional
    public Image completeImage(String objectKey) {
        Image image = imageRepository
                .findByObjectKey(ObjectKey.from(objectKey))
                .orElseThrow(() -> new CustomException(IMAGE_NOT_FOUND));

        image.complete();

        log.info("[CommonImageService] 이미지 완료 처리: imageId={}", image.getId());

        return image;
    }

    /**
     * 이미지의 다운로드 URL을 새로 발급합니다.
     * URL은 만료되므로 저장하지 않고 조회할 때마다 발급합니다.
     */
    public String generateDownloadUrl(Image image) {
        return r2StorageClient.generateDownloadUrl(image.getObjectKey()).url();
    }
}
