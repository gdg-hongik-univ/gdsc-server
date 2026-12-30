package com.gdschongik.gdsc.domain.projecttrack.dao;

import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackSemesterResponse;
import java.util.List;

public interface ProjectTrackCustomRepository {

    List<ProjectTrackSemesterResponse> findAllProjectTrackSemesters();

    long countAllProjects();
}
