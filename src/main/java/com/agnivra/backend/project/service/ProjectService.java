package com.agnivra.backend.project.service;

import com.agnivra.backend.enums.ProjectStatus;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.project.dto.CreateProjectRequest;
import com.agnivra.backend.project.dto.ProjectResponse;
import com.agnivra.backend.project.entity.Project;
import com.agnivra.backend.project.repository.ProjectRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectIdGeneratorService projectIdGeneratorService;

    public ProjectService(
            ProjectRepository projectRepository,
            ProjectIdGeneratorService projectIdGeneratorService
    ) {
        this.projectRepository = projectRepository;
        this.projectIdGeneratorService = projectIdGeneratorService;
    }

    public ProjectResponse createProject(CreateProjectRequest request) {

        Project project = new Project();

        project.setProjectId(
                projectIdGeneratorService.generateProjectId()
        );

        project.setTitle(clean(request.getTitle()));
        project.setDescription(clean(request.getDescription()));
        project.setBudget(request.getBudget());
        project.setStartDate(request.getStartDate());
        project.setDeadline(request.getDeadline());

        project.setStatus(ProjectStatus.PENDING);

        Project savedProject =
                projectRepository.save(project);

        return mapToResponse(savedProject);
    }

    @Transactional(readOnly = true)
    public Page<ProjectResponse> getAllProjects(Pageable pageable) {

        return projectRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long id) {

        return mapToResponse(
                findProjectEntityById(id)
        );
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProjectByProjectId(String projectId) {

        Project project = projectRepository
                .findByProjectId(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with project ID: " + projectId
                        )
                );

        return mapToResponse(project);
    }

    public ProjectResponse updateProject(
            Long id,
            CreateProjectRequest request
    ) {

        Project project = findProjectEntityById(id);

        if (request.getTitle() != null) {
            project.setTitle(clean(request.getTitle()));
        }

        if (request.getDescription() != null) {
            project.setDescription(clean(request.getDescription()));
        }

        if (request.getBudget() != null) {
            project.setBudget(request.getBudget());
        }

        if (request.getStartDate() != null) {
            project.setStartDate(request.getStartDate());
        }

        if (request.getDeadline() != null) {
            project.setDeadline(request.getDeadline());
        }

        Project updatedProject =
                projectRepository.save(project);

        return mapToResponse(updatedProject);
    }

    public ProjectResponse updateProjectStatus(
            Long id,
            ProjectStatus status
    ) {

        Project project = findProjectEntityById(id);

        project.setStatus(status);

        Project updatedProject =
                projectRepository.save(project);

        return mapToResponse(updatedProject);
    }

    public void deleteProject(Long id) {

        Project project = findProjectEntityById(id);

        projectRepository.delete(project);
    }

    @Transactional(readOnly = true)
    public Project findProjectEntityById(Long id) {

        return projectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with ID: " + id
                        )
                );
    }

    private ProjectResponse mapToResponse(Project project) {

        return ProjectResponse.builder()
                .id(project.getId())
                .projectId(project.getProjectId())
                .title(project.getTitle())
                .description(project.getDescription())
                .budget(project.getBudget())
                .startDate(project.getStartDate())
                .deadline(project.getDeadline())
                .status(project.getStatus())
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .build();
    }

    private String clean(String value) {

        return value == null
                ? null
                : value.trim();
    }
}