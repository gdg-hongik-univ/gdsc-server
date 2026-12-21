package com.gdschongik.gdsc.global.common.constant;

import com.gdschongik.gdsc.domain.common.model.SemesterType;
import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseProceedingType;
import com.gdschongik.gdsc.domain.projecttrack.domain.CourseType;
import java.util.List;

public class TestProjectTrackConstant {

    private TestProjectTrackConstant() {}

    public static final Semester PROJECT_TRACK_SEMESTER = Semester.of(2026, SemesterType.SECOND);
    public static final String PROJECT_TRACK_LEAD_NAME = "김홍익";
    public static final List<String> PROJECT_TRACK_MENTOR_NAMES = List.of("이홍익", "박홍익");
    public static final String COURSE_EVENT_NAME = "프로젝트 트랙 온보딩";
    public static final CourseProceedingType COURSE_PROCEEDING_TYPE = CourseProceedingType.OFFLINE;
    public static final String COURSE_DESCRIPTION = "파트장 및 멘토와 첫 만남을 진행했어요";
    public static final CourseType COURSE_TYPE = CourseType.MISSION;
}
