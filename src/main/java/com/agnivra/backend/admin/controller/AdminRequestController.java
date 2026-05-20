package com.agnivra.backend.admin.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.enums.RequestStatus;
import com.agnivra.backend.request.dto.ProjectRequestResponse;
import com.agnivra.backend.request.dto.RequestStatusUpdateRequest;
import com.agnivra.backend.request.service.ProjectRequestService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/requests")
@PreAuthorize("hasRole('ADMIN')")
public class AdminRequestController {

    private final ProjectRequestService projectRequestService;

    public AdminRequestController(ProjectRequestService projectRequestService) {
        this.projectRequestService = projectRequestService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ProjectRequestResponse>>> getAllRequests(
            @RequestParam(required = false) RequestStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<ProjectRequestResponse> requests =
                projectRequestService.getAllRequestsForAdmin(status, page, size);

        return ResponseEntity.ok(
                ApiResponse.success("Project requests fetched successfully", requests)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectRequestResponse>> getRequestById(
            @PathVariable Long id
    ) {
        ProjectRequestResponse request =
                projectRequestService.getRequestByIdForAdmin(id);

        return ResponseEntity.ok(
                ApiResponse.success("Project request fetched successfully", request)
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<ProjectRequestResponse>> updateRequestStatus(
            @PathVariable Long id,
            @RequestBody RequestStatusUpdateRequest request
    ) {
        ProjectRequestResponse updatedRequest =
                projectRequestService.updateRequestStatus(id, request);

        return ResponseEntity.ok(
                ApiResponse.success("Project request status updated successfully", updatedRequest)
        );
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<ApiResponse<ProjectRequestResponse>> acceptRequest(
            @PathVariable Long id,
            @RequestParam(required = false) String adminNote
    ) {
        ProjectRequestResponse acceptedRequest =
                projectRequestService.acceptRequest(id, adminNote);

        return ResponseEntity.ok(
                ApiResponse.success("Project request accepted successfully", acceptedRequest)
        );
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<ProjectRequestResponse>> rejectRequest(
            @PathVariable Long id,
            @RequestParam(required = false) String adminNote
    ) {
        ProjectRequestResponse rejectedRequest =
                projectRequestService.rejectRequest(id, adminNote);

        return ResponseEntity.ok(
                ApiResponse.success("Project request rejected successfully", rejectedRequest)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRequest(
            @PathVariable Long id
    ) {
        projectRequestService.deleteRequest(id);

        return ResponseEntity.ok(
                ApiResponse.success("Project request deleted successfully", null)
        );
    }
}