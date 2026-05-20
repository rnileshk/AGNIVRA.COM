package com.agnivra.backend.admin.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.project.dto.CreateProjectRequest;
import com.agnivra.backend.project.dto.ProjectResponse;
import com.agnivra.backend.project.service.ProjectService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/projects")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProjectController {

    private final ProjectService projectService;

    public AdminProjectController(
            ProjectService projectService
    ) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectResponse>>
    createProject(
            @RequestBody CreateProjectRequest request
    ) {

        ProjectResponse project =
                projectService.createProject(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                "Project created successfully",
                                project
                        )
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProjectResponse>>>
    getAllProjects(
            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        Page<ProjectResponse> projects =
                projectService.getAllProjects(pageable);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Projects fetched successfully",
                        projects
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponse>>
    getProjectById(
            @PathVariable Long id
    ) {

        ProjectResponse project =
                projectService.getProjectById(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Project fetched successfully",
                        project
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectResponse>>
    updateProject(
            @PathVariable Long id,
            @RequestBody CreateProjectRequest request
    ) {

        ProjectResponse project =
                projectService.updateProject(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Project updated successfully",
                        project
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>
    deleteProject(
            @PathVariable Long id
    ) {

        projectService.deleteProject(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Project deleted successfully",
                        null
                )
        );
    }
}