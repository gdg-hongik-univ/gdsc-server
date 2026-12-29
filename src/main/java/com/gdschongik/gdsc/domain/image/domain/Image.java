package com.gdschongik.gdsc.domain.image.domain;

import static com.gdschongik.gdsc.global.exception.ErrorCode.*;

import com.gdschongik.gdsc.domain.common.model.BaseEntity;
import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.global.exception.CustomException;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 업로드 후 저장되지 않은 이미지를 찾기 위해, 다른 엔티티에 연결되기 전까지 PENDING 상태 유지
 */
@Entity
@Getter
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "image_type")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class Image extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "image_id")
    private Long id;

    @Enumerated(EnumType.STRING)
    private ImageStatus status;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "object_key", unique = true))
    private ObjectKey objectKey;

    protected Image(ObjectKey objectKey) {
        validateObjectKeyNotNull(objectKey);
        this.status = ImageStatus.PENDING;
        this.objectKey = objectKey;
    }

    private void validateObjectKeyNotNull(ObjectKey objectKey) {
        if (objectKey == null) {
            throw new CustomException(STORAGE_INVALID_OBJECT_KEY);
        }
    }

    /**
     * 연결 없이 완료되는 것을 막기 위해 자식 엔티티의 연결 메서드에서만 호출
     */
    protected void complete() {
        validateCompletable();
        this.status = ImageStatus.COMPLETED;
    }

    private void validateCompletable() {
        if (status != ImageStatus.PENDING) {
            throw new CustomException(IMAGE_ALREADY_COMPLETED);
        }
    }
}
