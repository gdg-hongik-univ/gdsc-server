package com.gdschongik.gdsc.domain.image.domain;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;

import com.gdschongik.gdsc.domain.common.model.BaseEntity;
import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.global.exception.CustomException;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Image extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "image_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private ImageStatus status;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "object_key", unique = true))
    private ObjectKey objectKey;

    @Builder(access = AccessLevel.PRIVATE)
    private Image(ImageStatus status, ObjectKey objectKey) {
        this.status = status;
        this.objectKey = objectKey;
    }

    /**
     * 업로드 URL을 발급할 때 대기 상태의 이미지를 생성합니다.
     * 다른 엔티티에 연결되기 전까지 대기 상태로 남으므로, 업로드 도중 이탈한 이미지를 구분할 수 있습니다.
     */
    public static Image createPending(ObjectKey objectKey) {
        validateObjectKeyNotNull(objectKey);
        return Image.builder().status(ImageStatus.PENDING).objectKey(objectKey).build();
    }

    private static void validateObjectKeyNotNull(ObjectKey objectKey) {
        if (objectKey == null) {
            throw new CustomException(STORAGE_INVALID_OBJECT_KEY);
        }
    }

    // 데이터 변경 로직

    /**
     * 이미지를 다른 엔티티에 연결할 때 완료 처리합니다.
     * 이미 완료된 이미지는 다른 곳에서 사용 중이므로 다시 완료할 수 없습니다.
     */
    public void complete() {
        validateCompletable();
        this.status = ImageStatus.COMPLETED;
    }

    private void validateCompletable() {
        if (status != ImageStatus.PENDING) {
            throw new CustomException(IMAGE_ALREADY_COMPLETED);
        }
    }
}
