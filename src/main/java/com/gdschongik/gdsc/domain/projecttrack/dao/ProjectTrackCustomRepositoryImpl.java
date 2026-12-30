package com.gdschongik.gdsc.domain.projecttrack.dao;

import static com.gdschongik.gdsc.domain.projecttrack.domain.QProject.project;
import static com.gdschongik.gdsc.domain.projecttrack.domain.QProjectTrack.projectTrack;

import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackSemesterResponse;
import com.gdschongik.gdsc.domain.projecttrack.dto.response.QProjectTrackSemesterResponse;
import com.querydsl.jpa.impl.JPAQueryFactory;
import java.util.List;
import java.util.Objects;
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

    @Override
    public long countAllProjects() {
        return Objects.requireNonNull(
                queryFactory.select(project.count()).from(project).fetchOne());
    }
}
