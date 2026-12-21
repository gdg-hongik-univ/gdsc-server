package com.gdschongik.gdsc.domain.projecttrack.domain;

import com.gdschongik.gdsc.domain.common.model.BaseEntity;
import com.gdschongik.gdsc.domain.common.vo.Semester;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(uniqueConstraints = {@UniqueConstraint(columnNames = {"academic_year", "semester_type"})})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ProjectTrack extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_track_id")
    private Long id;

    @Embedded
    private Semester semester;

    private String leadName;

    @ElementCollection
    @CollectionTable(name = "project_track_mentor", joinColumns = @JoinColumn(name = "project_track_id"))
    @Column(name = "name")
    @OrderColumn(name = "position")
    private List<String> mentorNames = new ArrayList<>();

    @OrderBy("position asc")
    @OneToMany(mappedBy = "projectTrack", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Course> courses = new ArrayList<>();

    @OrderBy("position asc")
    @OneToMany(mappedBy = "projectTrack", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Project> projects = new ArrayList<>();

    @Builder(access = AccessLevel.PRIVATE)
    private ProjectTrack(Semester semester, String leadName, List<String> mentorNames) {
        this.semester = semester;
        this.leadName = leadName;
        this.mentorNames = new ArrayList<>(mentorNames);
    }

    public static ProjectTrack create(Semester semester, String leadName, List<String> mentorNames) {
        return ProjectTrack.builder()
                .semester(semester)
                .leadName(leadName)
                .mentorNames(mentorNames)
                .build();
    }
}
