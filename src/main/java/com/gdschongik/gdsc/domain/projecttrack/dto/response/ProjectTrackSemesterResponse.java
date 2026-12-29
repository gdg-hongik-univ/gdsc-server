package com.gdschongik.gdsc.domain.projecttrack.dto.response;

import com.gdschongik.gdsc.domain.common.model.SemesterType;
import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.querydsl.core.annotations.QueryProjection;
import io.swagger.v3.oas.annotations.media.Schema;

public record ProjectTrackSemesterResponse(
        @Schema(description = "학년도") Integer academicYear, @Schema(description = "학기") SemesterType semesterType) {

    @QueryProjection
    public ProjectTrackSemesterResponse(Semester semester) {
        this(
                semester == null ? null : semester.getAcademicYear(),
                semester == null ? null : semester.getSemesterType());
    }
}
