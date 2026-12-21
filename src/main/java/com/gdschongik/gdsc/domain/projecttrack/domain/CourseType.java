package com.gdschongik.gdsc.domain.projecttrack.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CourseType {
    MISSION("미션"),
    PLANNING("기획"),
    DEVELOPMENT("개발");

    private final String value;
}
