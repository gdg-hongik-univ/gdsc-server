package com.gdschongik.gdsc.domain.projecttrack.domain;

import com.gdschongik.gdsc.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Course extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Long id;

    private Integer position;

    private String eventName;

    @Enumerated(EnumType.STRING)
    private CourseProceedingType courseProceedingType;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    private CourseType courseType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_track_id")
    private ProjectTrack projectTrack;

    @Builder(access = AccessLevel.PRIVATE)
    private Course(
            Integer position,
            String eventName,
            CourseProceedingType courseProceedingType,
            String description,
            CourseType courseType,
            ProjectTrack projectTrack) {
        this.position = position;
        this.eventName = eventName;
        this.courseProceedingType = courseProceedingType;
        this.description = description;
        this.courseType = courseType;
        this.projectTrack = projectTrack;
        projectTrack.getCourses().add(this);
    }

    public static Course create(
            Integer position,
            String eventName,
            CourseProceedingType courseProceedingType,
            String description,
            CourseType courseType,
            ProjectTrack projectTrack) {
        return Course.builder()
                .position(position)
                .eventName(eventName)
                .courseProceedingType(courseProceedingType)
                .description(description)
                .courseType(courseType)
                .projectTrack(projectTrack)
                .build();
    }
}
