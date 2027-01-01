package com.gdschongik.gdsc.domain.projecttrack.domain;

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
@DiscriminatorValue("PROJECT")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProjectImage extends Image {

    // 프로젝트에 연결되기 전에는 null
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", unique = true)
    private Project project;

    @Builder(access = AccessLevel.PRIVATE)
    private ProjectImage(ObjectKey objectKey) {
        super(objectKey);
    }

    public static ProjectImage createPending(ObjectKey objectKey) {
        return ProjectImage.builder().objectKey(objectKey).build();
    }

    public void connect(Project project) {
        complete();
        this.project = project;
        project.getImages().add(this);
    }
}
