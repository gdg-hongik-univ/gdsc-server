package com.gdschongik.gdsc.domain.projecttrack.dao;

import static com.gdschongik.gdsc.domain.projecttrack.domain.QProjectTrack.projectTrack;

import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackSemesterResponse;
import com.gdschongik.gdsc.domain.projecttrack.dto.response.QProjectTrackSemesterResponse;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.List;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ProjectTrackCustomRepositoryImpl implements ProjectTrackCustomRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public List<ProjectTrackSemesterResponse> findAllProjectTrackSemesters() {
        return queryFactory
                .select(new QProjectTrackSemesterResponse(projectTrack.semester))
                .from(projectTrack)
                .orderBy(projectTrack.semester.academicYear.desc(), projectTrack.semester.semesterType.desc())
                .fetch();
    }
}
