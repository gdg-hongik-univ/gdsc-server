package com.gdschongik.gdsc.domain.projecttrack.application;

import com.gdschongik.gdsc.domain.image.application.CommonImageService;
import com.gdschongik.gdsc.domain.image.domain.Image;
import com.gdschongik.gdsc.domain.member.domain.Member;
import com.gdschongik.gdsc.domain.member.domain.service.MemberValidator;
import com.gdschongik.gdsc.domain.projecttrack.dao.ProjectTrackRepository;
import com.gdschongik.gdsc.domain.projecttrack.domain.Course;
import com.gdschongik.gdsc.domain.projecttrack.domain.Project;
import com.gdschongik.gdsc.domain.projecttrack.domain.ProjectTrack;
import com.gdschongik.gdsc.domain.projecttrack.dto.request.ProjectTrackCreateRequest;
import com.gdschongik.gdsc.global.util.MemberUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectTrackService {

    private final ProjectTrackRepository projectTrackRepository;
    private final MemberUtil memberUtil;
    private final MemberValidator memberValidator;
    private final CommonImageService commonImageService;

    @Transactional
    public void createProjectTrack(ProjectTrackCreateRequest request) {
        Member currentMember = memberUtil.getCurrentMember();
        memberValidator.validateAdminPermission(currentMember.getManageRole());

        ProjectTrack projectTrack = ProjectTrack.create(request.semester(), request.leadName(), request.mentorNames());

        List<ProjectTrackCreateRequest.CourseItem> courses = request.courses();
        for (int index = 0; index < courses.size(); index++) {
            ProjectTrackCreateRequest.CourseItem course = courses.get(index);
            Course.create(
                    index + 1,
                    course.eventName(),
                    course.courseProceedingType(),
                    course.description(),
                    course.courseType(),
                    projectTrack);
        }

        List<ProjectTrackCreateRequest.ProjectItem> projects = request.projects();
        for (int index = 0; index < projects.size(); index++) {
            ProjectTrackCreateRequest.ProjectItem project = projects.get(index);
            Image thumbnail = commonImageService.completeImage(project.thumbnailObjectKey());
            Project.create(
                    index + 1,
                    project.name(),
                    project.teamName(),
                    project.description(),
                    thumbnail,
                    project.memberNames(),
                    project.feLink(),
                    project.beLink(),
                    project.aiLink(),
                    projectTrack);
        }

        projectTrackRepository.save(projectTrack);

        log.info("[ProjectTrackService] 프로젝트 트랙 생성: projectTrackId={}", projectTrack.getId());
    }
}
