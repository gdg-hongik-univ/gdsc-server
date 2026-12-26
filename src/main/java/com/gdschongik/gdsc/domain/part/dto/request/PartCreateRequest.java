package com.gdschongik.gdsc.domain.part.dto.request;

import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.part.domain.PartType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record PartCreateRequest(
        @NotNull Semester semester,
        @NotNull PartType partType,
        @NotBlank @Schema(description = "썸네일 이미지 object key") String thumbnailObjectKey,
        @NotBlank String leadName,
        @NotNull List<String> introductions,
        @NotNull List<String> recommendations,
        @NotNull List<@NotNull @Valid Item> partSessions) {

    public record Item(@NotBlank String title, @NotBlank String description, @NotNull Boolean isHighlighted) {}
}
