package com.agnivra.backend.request.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.request.dto.CreateProjectRequest;
import com.agnivra.backend.request.dto.ProjectRequestResponse;
import com.agnivra.backend.request.service.ProjectRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/project-requests")
public class ProjectRequestController {

    private final ProjectRequestService projectRequestService;

    public ProjectRequestController(
            ProjectRequestService projectRequestService
    ) {
        this.projectRequestService = projectRequestService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectRequestResponse>>
    createProjectRequest(
            @Valid @RequestBody CreateProjectRequest request
    ) {

        ProjectRequestResponse response =
                projectRequestService.createProjectRequest(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                "Project request submitted successfully",
                                response
                        )
                );
    }

    @GetMapping("/track/{requestId}")
    public ResponseEntity<ApiResponse<ProjectRequestResponse>>
    trackProjectRequest(
            @PathVariable String requestId
    ) {

        ProjectRequestResponse response =
                projectRequestService.trackProjectRequest(requestId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Project request fetched successfully",
                        response
                )
        );
    }
}