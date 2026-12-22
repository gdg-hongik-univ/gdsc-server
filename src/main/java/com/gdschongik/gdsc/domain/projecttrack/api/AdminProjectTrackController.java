package com.gdschongik.gdsc.domain.projecttrack.api;

import com.gdschongik.gdsc.domain.projecttrack.application.ProjectTrackService;
import com.gdschongik.gdsc.domain.projecttrack.dto.request.ProjectTrackCreateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Project Track - Admin", description = "프로젝트 트랙 어드민 API입니다.")
@RestController
@RequestMapping("/admin/project-tracks")
@RequiredArgsConstructor
public class AdminProjectTrackController {

    private final ProjectTrackService projectTrackService;

    @Operation(summary = "프로젝트 트랙 개설", description = "프로젝트 트랙을 개설합니다.")
    @PostMapping
    public ResponseEntity<Void> createProjectTrack(@Valid @RequestBody ProjectTrackCreateRequest request) {
        projectTrackService.createProjectTrack(request);
        return ResponseEntity.ok().build();
    }
}
