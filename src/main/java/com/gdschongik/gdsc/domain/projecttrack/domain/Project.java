package com.gdschongik.gdsc.domain.projecttrack.domain;

import com.gdschongik.gdsc.domain.common.model.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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

    // todo: 향후 Image 엔티티로 변경
    @Column(columnDefinition = "TEXT")
    private String thumbnailUrl;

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

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProjectImage> images = new ArrayList<>();

    @Builder(access = AccessLevel.PRIVATE)
    private Project(
            Integer position,
            String name,
            String teamName,
            String description,
            String thumbnailUrl,
            List<String> memberNames,
            String feLink,
            String beLink,
            String aiLink,
            ProjectTrack projectTrack) {
        this.position = position;
        this.name = name;
        this.teamName = teamName;
        this.description = description;
        this.thumbnailUrl = thumbnailUrl;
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
            String thumbnailUrl,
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
                .thumbnailUrl(thumbnailUrl)
                .memberNames(memberNames)
                .feLink(feLink)
                .beLink(beLink)
                .aiLink(aiLink)
                .projectTrack(projectTrack)
                .build();
    }
}
