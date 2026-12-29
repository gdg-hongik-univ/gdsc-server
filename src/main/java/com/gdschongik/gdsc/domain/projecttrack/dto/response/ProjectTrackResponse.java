package com.gdschongik.gdsc.domain.projecttrack.dto.response;

import com.gdschongik.gdsc.domain.projecttrack.domain.Course;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseProceedingType;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseType;
import com.gdschongik.gdsc.domain.projecttrack.domain.Project;
import com.gdschongik.gdsc.domain.projecttrack.domain.ProjectTrack;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

public record ProjectTrackResponse(
        Long projectTrackId,
        @Schema(description = "프로젝트 트랙 총괄 이름") String leadName,
        @Schema(description = "멘토 이름 목록") List<String> mentorNames,
        @Schema(description = "코스 목록") List<CourseItem> courses,
        @Schema(description = "프로젝트 목록") List<ProjectItem> projects) {

    public static ProjectTrackResponse from(ProjectTrack projectTrack) {
        return new ProjectTrackResponse(
                projectTrack.getId(),
                projectTrack.getLeadName(),
                projectTrack.getMentorNames().stream().toList(),
                projectTrack.getCourses().stream().map(CourseItem::from).toList(),
                projectTrack.getProjects().stream().map(ProjectItem::from).toList());
    }

    public record CourseItem(
            @Schema(description = "코스 순서") Integer position,
            @Schema(description = "이벤트명") String eventName,
            @Schema(description = "진행 방식") CourseProceedingType courseProceedingType,
            @Schema(description = "코스 설명") String description,
            @Schema(description = "코스 타입") CourseType courseType) {

        private static CourseItem from(Course course) {
            return new CourseItem(
                    course.getPosition(),
                    course.getEventName(),
                    course.getCourseProceedingType(),
                    course.getDescription(),
                    course.getCourseType());
        }
    }

    public record ProjectItem(
            @Schema(description = "프로젝트 순서") Integer position,
            @Schema(description = "프로젝트명") String name,
            @Schema(description = "팀명") String teamName,
            @Schema(description = "프로젝트 설명") String description,
            @Schema(description = "썸네일 URL") String thumbnailUrl,
            @Schema(description = "멤버 이름 목록") List<String> memberNames,
            @Schema(description = "FE 레포 링크") String feLink,
            @Schema(description = "BE 레포 링크") String beLink,
            @Schema(description = "AI 레포 링크") String aiLink) {

        private static ProjectItem from(Project project) {
            return new ProjectItem(
                    project.getPosition(),
                    project.getName(),
                    project.getTeamName(),
                    project.getDescription(),
                    project.getThumbnailUrl(),
                    project.getMemberNames().stream().toList(),
                    project.getFeLink(),
                    project.getBeLink(),
                    project.getAiLink());
        }
    }
}
