package com.gdschongik.gdsc.domain.projecttrack.application;

import static com.gdschongik.gdsc.global.common.constant.StorageConstant.*;

import com.gdschongik.gdsc.domain.common.model.SemesterType;
import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.image.dao.ImageRepository;
import com.gdschongik.gdsc.domain.image.dto.request.ImageUploadUrlRequest;
import com.gdschongik.gdsc.domain.image.dto.response.ImageUploadUrlResponse;
import com.gdschongik.gdsc.domain.member.domain.Member;
import com.gdschongik.gdsc.domain.member.domain.service.MemberValidator;
import com.gdschongik.gdsc.domain.projecttrack.dao.ProjectTrackRepository;
import com.gdschongik.gdsc.domain.projecttrack.domain.Course;
import com.gdschongik.gdsc.domain.projecttrack.domain.Project;
import com.gdschongik.gdsc.domain.projecttrack.domain.ProjectImage;
import com.gdschongik.gdsc.domain.projecttrack.domain.ProjectTrack;
import com.gdschongik.gdsc.domain.projecttrack.dto.request.ProjectTrackCreateRequest;
import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackResponse;
import com.gdschongik.gdsc.domain.projecttrack.dto.response.ProjectTrackSemesterResponse;
import com.gdschongik.gdsc.global.util.MemberUtil;
import com.gdschongik.gdsc.infra.storage.client.R2StorageClient;
import com.gdschongik.gdsc.infra.storage.dto.PresignedUrlDto;
import com.gdschongik.gdsc.infra.storage.key.ObjectKeyGenerator;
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
    private final ImageRepository imageRepository;
    private final MemberUtil memberUtil;
    private final MemberValidator memberValidator;
    private final ObjectKeyGenerator objectKeyGenerator;
    private final R2StorageClient r2StorageClient;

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
            Project.create(
                    index + 1,
                    project.name(),
                    project.teamName(),
                    project.description(),
                    project.thumbnailUrl(),
                    project.memberNames(),
                    project.feLink(),
                    project.beLink(),
                    project.aiLink(),
                    projectTrack);
        }

        projectTrackRepository.save(projectTrack);

        log.info("[ProjectTrackService] 프로젝트 트랙 생성: projectTrackId={}", projectTrack.getId());
    }

    @Transactional
    public ImageUploadUrlResponse createProjectImageUploadUrl(ImageUploadUrlRequest request) {
        Member currentMember = memberUtil.getCurrentMember();
        memberValidator.validateAdminPermission(currentMember.getManageRole());

        ObjectKey objectKey = objectKeyGenerator.generate(PROJECT_OBJECT_KEY_PREFIX);
        PresignedUrlDto upload = r2StorageClient.generateUploadUrl(objectKey, request.contentType());

        ProjectImage projectImage = ProjectImage.createPending(objectKey);
        imageRepository.save(projectImage);

        log.info("[ProjectTrackService] 프로젝트 이미지 업로드 URL 발급: imageId={}", projectImage.getId());

        return ImageUploadUrlResponse.from(upload);
    }

    /**
     * 프로젝트 트랙이 개설된 학기를 최신순으로 반환합니다.
     * 같은 학년도에서는 2학기가 1학기보다 먼저 나옵니다.
     */
    public List<ProjectTrackSemesterResponse> getAllProjectTrackSemesters() {
        return projectTrackRepository.findAllProjectTrackSemesters();
    }

    /**
     * 학년도와 학기가 모두 일치하는 프로젝트 트랙을 멘토, 코스, 프로젝트와 함께 반환합니다.
     * 학기당 프로젝트 트랙은 최대 1개이며, 일치하는 프로젝트 트랙이 없으면 빈 목록을 반환합니다.
     */
    public List<ProjectTrackResponse> getAllProjectTracksBySemester(Integer academicYear, SemesterType semesterType) {
        Semester semester = Semester.of(academicYear, semesterType);
        return projectTrackRepository.findAllBySemester(semester).stream()
                .map(ProjectTrackResponse::from)
                .toList();
    }
}
