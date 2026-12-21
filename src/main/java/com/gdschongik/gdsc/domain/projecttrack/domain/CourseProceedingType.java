package com.gdschongik.gdsc.domain.projecttrack.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CourseProceedingType {
    ONLINE("온라인"),
    OFFLINE("오프라인");

    private final String value;
}
