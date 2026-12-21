package com.gdschongik.gdsc.domain.projecttrack.dto.request;

import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseProceedingType;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record ProjectTrackCreateRequest(
        @NotNull Semester semester,
        @NotBlank String leadName,
        @NotNull List<String> mentorNames,
        @NotNull List<@NotNull @Valid Item> courses) {

    public record Item(
            @NotBlank String eventName,
            @NotNull CourseProceedingType courseProceedingType,
            @NotBlank String description,
            @NotNull CourseType courseType) {}
}
