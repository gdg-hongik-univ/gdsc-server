package com.gdschongik.gdsc.domain.projecttrack.api;

import com.gdschongik.gdsc.domain.common.model.SemesterType;
import com.gdschongik.gdsc.domain.projecttrack.application.ProjectTrackService;
import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackResponse;
import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackSemesterResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Project Track - Common", description = "공통 프로젝트 트랙 API입니다.")
@RestController
@RequestMapping("/common/project-tracks")
@RequiredArgsConstructor
public class CommonProjectTrackController {

    private final ProjectTrackService projectTrackService;

    @Operation(summary = "프로젝트 트랙 개설 학기 목록 조회", description = "프로젝트 트랙이 개설된 학년도와 학기 조합을 최신순으로 조회합니다.")
    @GetMapping("/semesters")
    public ResponseEntity<List<ProjectTrackSemesterResponse>> getAllProjectTrackSemesters() {
        var response = projectTrackService.getAllProjectTrackSemesters();
        return ResponseEntity.ok().body(response);
    }

    @Operation(
            summary = "학기별 프로젝트 트랙 조회",
            description = "학년도와 학기가 일치하는 프로젝트 트랙을 조회합니다. 학기당 프로젝트 트랙은 최대 1개이며, 없으면 빈 목록을 반환합니다.")
    @GetMapping
    public ResponseEntity<List<ProjectTrackResponse>> getAllProjectTracksBySemester(
            @RequestParam(name = "academicYear") Integer academicYear,
            @RequestParam(name = "semesterType") SemesterType semesterType) {
        var response = projectTrackService.getAllProjectTracksBySemester(academicYear, semesterType);
        return ResponseEntity.ok().body(response);
    }
}
