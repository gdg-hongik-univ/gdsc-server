package com.gdschongik.gdsc.domain.image.dto.request;

import static com.gdschongik.gdsc.global.common.constant.RegexConstant.*;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ImageUploadUrlRequest(
        @NotBlank
                @Pattern(
                        regexp = IMAGE_CONTENT_TYPE,
                        message = "이미지 Content-Type은 " + IMAGE_CONTENT_TYPE + " 형식이어야 합니다.")
                @Schema(description = "업로드할 이미지의 Content-Type", pattern = IMAGE_CONTENT_TYPE, example = "image/png")
                String contentType) {}
