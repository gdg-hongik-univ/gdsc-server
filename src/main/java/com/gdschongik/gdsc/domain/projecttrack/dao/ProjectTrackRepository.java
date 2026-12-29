package com.gdschongik.gdsc.domain.projecttrack.dao;

import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.projecttrack.domain.ProjectTrack;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectTrackRepository extends JpaRepository<ProjectTrack, Long>, ProjectTrackCustomRepository {

    List<ProjectTrack> findAllBySemester(Semester semester);
}
