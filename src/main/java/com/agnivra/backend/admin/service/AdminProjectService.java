package com.agnivra.backend.admin.service;

import com.agnivra.backend.enums.ProjectStatus;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.project.dto.AssignEmployeeRequest;
import com.agnivra.backend.project.dto.ProjectResponse;
import com.agnivra.backend.project.dto.ProjectStatusUpdateRequest;
import com.agnivra.backend.project.entity.Project;
import com.agnivra.backend.project.entity.ProjectEmployeeAssignment;
import com.agnivra.backend.project.repository.ProjectRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AdminProjectService {

    private final ProjectRepository projectRepository;

    public AdminProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Page<ProjectResponse> getAllProjects(Pageable pageable) {
        return projectRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public ProjectResponse getProjectById(Long id) {
        return mapToResponse(getProjectEntity(id));
    }

    public ProjectResponse assignEmployee(Long projectId, AssignEmployeeRequest request) {
        Project project = getProjectEntity(projectId);

        ProjectEmployeeAssignment assignment = new ProjectEmployeeAssignment();
        assignment.setEmployeeId(request.getEmployeeIds());
        assignment.setProject(project);

        project.getEmployees().add(assignment);

        return mapToResponse(projectRepository.save(project));
    }

    public ProjectResponse updateProjectStatus(Long id, ProjectStatusUpdateRequest request) {
        Project project = getProjectEntity(id);

        ProjectStatus status = request.getStatus();
        project.setStatus(status);

        return mapToResponse(projectRepository.save(project));
    }

    private Project getProjectEntity(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    private ProjectResponse mapToResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .projectId(project.getProjectId())
                .title(project.getTitle())
                .description(project.getDescription())
                .budget(project.getBudget())
                .status(project.getStatus())
                .startDate(project.getStartDate())
                .deadline(project.getDeadline())
                .createdAt(project.getCreatedAt())
                .updatedAt(project.getUpdatedAt())
                .build();
    }
}