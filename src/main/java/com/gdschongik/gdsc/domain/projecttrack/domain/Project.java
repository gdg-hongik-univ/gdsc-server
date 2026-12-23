package com.gdschongik.gdsc.domain.projecttrack.domain;

import com.gdschongik.gdsc.domain.common.model.BaseEntity;
import com.gdschongik.gdsc.domain.common.vo.Image;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderColumn;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Project extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private Long id;

    private Integer position;

    private String name;

    private String teamName;

    private String description;

    @Embedded
    @AttributeOverride(name = "objectKey.value", column = @Column(name = "thumbnail_object_key"))
    private Image thumbnail;

    @ElementCollection
    @CollectionTable(name = "project_member", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "name")
    @OrderColumn(name = "position")
    private List<String> memberNames = new ArrayList<>();

    @Column(columnDefinition = "TEXT")
    private String feLink;

    @Column(columnDefinition = "TEXT")
    private String beLink;

    @Column(columnDefinition = "TEXT")
    private String aiLink;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_track_id")
    private ProjectTrack projectTrack;

    @Builder(access = AccessLevel.PRIVATE)
    private Project(
            Integer position,
            String name,
            String teamName,
            String description,
            Image thumbnail,
            List<String> memberNames,
            String feLink,
            String beLink,
            String aiLink,
            ProjectTrack projectTrack) {
        this.position = position;
        this.name = name;
        this.teamName = teamName;
        this.description = description;
        this.thumbnail = thumbnail;
        this.memberNames = new ArrayList<>(memberNames);
        this.feLink = feLink;
        this.beLink = beLink;
        this.aiLink = aiLink;
        this.projectTrack = projectTrack;
        projectTrack.getProjects().add(this);
    }

    public static Project create(
            Integer position,
            String name,
            String teamName,
            String description,
            Image thumbnail,
            List<String> memberNames,
            String feLink,
            String beLink,
            String aiLink,
            ProjectTrack projectTrack) {
        return Project.builder()
                .position(position)
                .name(name)
                .teamName(teamName)
                .description(description)
                .thumbnail(thumbnail)
                .memberNames(memberNames)
                .feLink(feLink)
                .beLink(beLink)
                .aiLink(aiLink)
                .projectTrack(projectTrack)
                .build();
    }
}
