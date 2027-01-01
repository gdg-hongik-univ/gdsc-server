package com.gdschongik.gdsc.domain.part.domain;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.Image;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@DiscriminatorValue("PART")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PartImage extends Image {

    // 파트에 연결되기 전에는 null
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "part_id", unique = true)
    private Part part;

    @Builder(access = AccessLevel.PRIVATE)
    private PartImage(ObjectKey objectKey) {
        super(objectKey);
    }

    public static PartImage createPending(ObjectKey objectKey) {
        return PartImage.builder().objectKey(objectKey).build();
    }

    public void connect(Part part) {
        complete();
        this.part = part;
        part.getImages().add(this);
    }
}
