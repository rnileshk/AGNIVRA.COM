package com.agnivra.backend.admin.service;

import com.agnivra.backend.admin.dto.StatusUpdateRequest;
import com.agnivra.backend.email.service.EmailService;
import com.agnivra.backend.enums.NotificationType;
import com.agnivra.backend.enums.RequestStatus;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.notification.service.NotificationService;
import com.agnivra.backend.request.dto.ProjectRequestResponse;
import com.agnivra.backend.request.entity.ProjectRequest;
import com.agnivra.backend.request.repository.ProjectRequestRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AdminRequestService {

    private final ProjectRequestRepository projectRequestRepository;
    private final EmailService emailService;
    private final NotificationService notificationService;

    public AdminRequestService(
            ProjectRequestRepository projectRequestRepository,
            EmailService emailService,
            NotificationService notificationService
    ) {
        this.projectRequestRepository = projectRequestRepository;
        this.emailService = emailService;
        this.notificationService = notificationService;
    }

    public Page<ProjectRequestResponse> getAllRequests(Pageable pageable) {
        return projectRequestRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public ProjectRequestResponse getRequestById(Long id) {
        return mapToResponse(getRequestEntity(id));
    }

    public ProjectRequestResponse updateRequestStatus(
            Long id,
            StatusUpdateRequest statusUpdateRequest
    ) {
        ProjectRequest request = getRequestEntity(id);

        request.updateStatus(
                statusUpdateRequest.getStatus(),
                statusUpdateRequest.getAdminNote()
        );

        ProjectRequest savedRequest =
                projectRequestRepository.save(request);

        createNotificationSafely(
                "Project Request Status Updated",
                "Your request " + savedRequest.getRequestId()
                        + " is now " + savedRequest.getStatus(),
                savedRequest.getClientEmail()
        );

        sendStatusEmailSafely(savedRequest);

        return mapToResponse(savedRequest);
    }

    public ProjectRequestResponse acceptRequest(Long id, String adminNote) {
        ProjectRequest request = getRequestEntity(id);

        request.markAccepted(adminNote);

        ProjectRequest savedRequest =
                projectRequestRepository.save(request);

        createNotificationSafely(
                "Project Request Accepted",
                "Your request " + savedRequest.getRequestId()
                        + " has been accepted.",
                savedRequest.getClientEmail()
        );

        sendStatusEmailSafely(savedRequest);

        return mapToResponse(savedRequest);
    }

    public ProjectRequestResponse rejectRequest(Long id, String adminNote) {
        ProjectRequest request = getRequestEntity(id);

        request.markRejected(adminNote);

        ProjectRequest savedRequest =
                projectRequestRepository.save(request);

        createNotificationSafely(
                "Project Request Rejected",
                "Your request " + savedRequest.getRequestId()
                        + " has been rejected.",
                savedRequest.getClientEmail()
        );

        sendStatusEmailSafely(savedRequest);

        return mapToResponse(savedRequest);
    }

    private ProjectRequest getRequestEntity(Long id) {
        return projectRequestRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project request not found with id: " + id
                        )
                );
    }

    private void createNotificationSafely(
            String title,
            String message,
            String receiverEmail
    ) {
        try {
            notificationService.createNotification(
                    title,
                    message,
                    NotificationType.SYSTEM,
                    receiverEmail
            );
        } catch (Exception ignored) {
            // Notification failure should not block admin action.
        }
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
            // Email failure should not block admin action.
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
                .status(request.getStatus())
                .adminNote(request.getAdminNote())
                .deleted(request.getDeleted())
                .createdAt(request.getCreatedAt())
                .updatedAt(request.getUpdatedAt())
                .build();
    }
}