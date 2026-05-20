package com.agnivra.backend.request.service;

import com.agnivra.backend.email.service.EmailService;
import com.agnivra.backend.enums.RequestStatus;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.request.dto.CreateProjectRequest;
import com.agnivra.backend.request.dto.ProjectRequestResponse;
import com.agnivra.backend.request.dto.RequestStatusUpdateRequest;
import com.agnivra.backend.request.entity.ProjectRequest;
import com.agnivra.backend.request.repository.ProjectRequestRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProjectRequestService {

    private final ProjectRequestRepository projectRequestRepository;
    private final RequestIdGeneratorService requestIdGeneratorService;
    private final EmailService emailService;

    public ProjectRequestService(
            ProjectRequestRepository projectRequestRepository,
            RequestIdGeneratorService requestIdGeneratorService,
            EmailService emailService
    ) {
        this.projectRequestRepository = projectRequestRepository;
        this.requestIdGeneratorService = requestIdGeneratorService;
        this.emailService = emailService;
    }

    public ProjectRequestResponse createProjectRequest(CreateProjectRequest request) {

        ProjectRequest projectRequest = new ProjectRequest();

        projectRequest.setRequestId(requestIdGeneratorService.generateRequestId());
        projectRequest.setClientName(clean(request.getClientName()));
        projectRequest.setClientEmail(cleanEmail(request.getEmail()));
        projectRequest.setClientPhone(clean(request.getPhone()));
        projectRequest.setCompanyName(clean(request.getCompanyName()));
        projectRequest.setProjectTitle(clean(request.getProjectTitle()));
        projectRequest.setServiceType(clean(request.getProjectCategory()));
        projectRequest.setBudgetRange(clean(request.getBudgetRange()));
        projectRequest.setTimeline(clean(request.getTimeline()));
        projectRequest.setDescription(clean(request.getDescription()));
        projectRequest.setRequiredFeatures(clean(request.getRequiredFeatures()));
        projectRequest.setStatus(RequestStatus.PENDING);
        projectRequest.setDeleted(false);

        ProjectRequest savedRequest =
                projectRequestRepository.save(projectRequest);

        try {
            emailService.sendAdminNewRequestEmail(
                    savedRequest.getRequestId(),
                    savedRequest.getClientName(),
                    savedRequest.getClientEmail(),
                    savedRequest.getClientPhone(),
                    savedRequest.getServiceType(),
                    savedRequest.getBudgetRange(),
                    savedRequest.getTimeline(),
                    savedRequest.getDescription()
            );

            emailService.sendClientRequestSubmittedEmail(
                    savedRequest.getClientEmail(),
                    savedRequest.getClientName(),
                    savedRequest.getRequestId(),
                    savedRequest.getServiceType()
            );
        } catch (Exception ignored) {
            // Email failure should not block request creation.
        }

        return mapToResponse(savedRequest);
    }

    @Transactional(readOnly = true)
    public ProjectRequestResponse trackProjectRequest(String requestId) {

        ProjectRequest projectRequest = projectRequestRepository
                .findByRequestId(requestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project request not found with request ID: " + requestId
                        )
                );

        return mapToResponse(projectRequest);
    }

    @Transactional(readOnly = true)
    public Page<ProjectRequestResponse> getAllProjectRequests(
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(Sort.Direction.DESC, "createdAt")
                );

        return projectRequestRepository
                .findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<ProjectRequestResponse> getRequestsByStatus(
            RequestStatus status,
            int page,
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(Sort.Direction.DESC, "createdAt")
                );

        return projectRequestRepository
                .findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public ProjectRequestResponse getProjectRequestById(Long id) {

        ProjectRequest request =
                findRequestEntityById(id);

        return mapToResponse(request);
    }

    public ProjectRequestResponse updateProjectRequestStatus(
            Long id,
            RequestStatusUpdateRequest request
    ) {

        ProjectRequest projectRequest =
                findRequestEntityById(id);

        projectRequest.updateStatus(
                request.getStatus(),
                request.getAdminNote()
        );

        ProjectRequest updatedRequest =
                projectRequestRepository.save(projectRequest);

        try {
            emailService.sendClientStatusUpdatedEmail(
                    updatedRequest.getClientEmail(),
                    updatedRequest.getClientName(),
                    updatedRequest.getRequestId(),
                    updatedRequest.getStatus().name(),
                    updatedRequest.getAdminNote()
            );
        } catch (Exception ignored) {
            // Email failure should not block status update.
        }

        return mapToResponse(updatedRequest);
    }

    public ProjectRequestResponse acceptRequest(
            Long id,
            String adminNote
    ) {

        ProjectRequest projectRequest =
                findRequestEntityById(id);

        projectRequest.markAccepted(adminNote);

        ProjectRequest updatedRequest =
                projectRequestRepository.save(projectRequest);

        sendStatusEmailSafely(updatedRequest);

        return mapToResponse(updatedRequest);
    }

    public ProjectRequestResponse rejectRequest(
            Long id,
            String adminNote
    ) {

        ProjectRequest projectRequest =
                findRequestEntityById(id);

        projectRequest.markRejected(adminNote);

        ProjectRequest updatedRequest =
                projectRequestRepository.save(projectRequest);

        sendStatusEmailSafely(updatedRequest);

        return mapToResponse(updatedRequest);
    }

    public void deleteProjectRequest(Long id) {

        ProjectRequest projectRequest =
                findRequestEntityById(id);

        projectRequest.softDelete();

        projectRequestRepository.save(projectRequest);
    }

    @Transactional(readOnly = true)
    public ProjectRequest findRequestEntityById(Long id) {

        return projectRequestRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project request not found with ID: " + id
                        )
                );
    }

    /*
     * Compatibility methods for AdminRequestController
     */
    @Transactional(readOnly = true)
    public Page<ProjectRequestResponse> getAllRequestsForAdmin(
            RequestStatus status,
            int page,
            int size
    ) {
        if (status == null) {
            return getAllProjectRequests(page, size);
        }

        return getRequestsByStatus(status, page, size);
    }

    @Transactional(readOnly = true)
    public ProjectRequestResponse getRequestByIdForAdmin(Long id) {
        return getProjectRequestById(id);
    }

    public ProjectRequestResponse updateRequestStatus(
            Long id,
            RequestStatusUpdateRequest request
    ) {
        return updateProjectRequestStatus(id, request);
    }

    public void deleteRequest(Long id) {
        deleteProjectRequest(id);
    }

    private void sendStatusEmailSafely(ProjectRequest request) {
        try {
            emailService.sendClientStatusUpdatedEmail(
                    request.getClientEmail(),
                    request.getClientName(),
                    request.getRequestId(),
                    request.getStatus().name(),
                    request.getAdminNote()
            );
        } catch (Exception ignored) {
            // Email failure should not block request status update.
        }
    }

    private ProjectRequestResponse mapToResponse(ProjectRequest request) {

        return ProjectRequestResponse.builder()
                .id(request.getId())
                .requestId(request.getRequestId())
                .clientName(request.getClientName())
                .clientEmail(request.getClientEmail())
                .clientPhone(request.getClientPhone())
                .companyName(request.getCompanyName())
                .projectTitle(request.getProjectTitle())
                .serviceType(request.getServiceType())
                .budgetRange(request.getBudgetRange())
                .timeline(request.getTimeline())
                .description(request.getDescription())
                .requiredFeatures(request.getRequiredFeatures())
                .adminNote(request.getAdminNote())
                .status(request.getStatus())
                .deleted(request.getDeleted())
                .createdAt(request.getCreatedAt())
                .updatedAt(request.getUpdatedAt())
                .build();
    }

    private String clean(String value) {
        return value == null ? null : value.trim();
    }

    private String cleanEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }

        return email.trim().toLowerCase();
    }
}