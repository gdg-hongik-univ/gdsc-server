package com.gdschongik.gdsc.domain.projecttrack.dto.request;

import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseProceedingType;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record ProjectTrackCreateRequest(
        @NotNull Semester semester,
        @NotBlank String leadName,
        @NotNull List<String> mentorNames,
        @NotNull List<@NotNull @Valid CourseItem> courses,
        @NotNull List<@NotNull @Valid ProjectItem> projects) {

    public record CourseItem(
            @NotBlank String eventName,
            @NotNull CourseProceedingType courseProceedingType,
            @NotBlank String description,
            @NotNull CourseType courseType) {}

    public record ProjectItem(
            @NotBlank String name,
            @NotBlank String teamName,
            @NotBlank String description,
            @NotBlank @Schema(description = "썸네일 이미지 object key") String thumbnailObjectKey,
            @NotNull List<String> memberNames,
            String feLink,
            String beLink,
            String aiLink) {}
}
