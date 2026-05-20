package com.agnivra.backend.request.dto;

import com.agnivra.backend.enums.RequestStatus;

import java.time.LocalDateTime;

public class ProjectRequestResponse {

    private Long id;
    private String requestId;
    private String clientName;
    private String clientEmail;
    private String clientPhone;
    private String companyName;
    private String projectTitle;
    private String serviceType;
    private String budgetRange;
    private String timeline;
    private String description;
    private String requiredFeatures;
    private String adminNote;
    private RequestStatus status;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProjectRequestResponse() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final ProjectRequestResponse response =
                new ProjectRequestResponse();

        public Builder id(Long id) {
            response.id = id;
            return this;
        }

        public Builder requestId(String requestId) {
            response.requestId = requestId;
            return this;
        }

        public Builder clientName(String clientName) {
            response.clientName = clientName;
            return this;
        }

        public Builder clientEmail(String clientEmail) {
            response.clientEmail = clientEmail;
            return this;
        }

        public Builder clientPhone(String clientPhone) {
            response.clientPhone = clientPhone;
            return this;
        }

        public Builder companyName(String companyName) {
            response.companyName = companyName;
            return this;
        }

        public Builder projectTitle(String projectTitle) {
            response.projectTitle = projectTitle;
            return this;
        }

        public Builder serviceType(String serviceType) {
            response.serviceType = serviceType;
            return this;
        }

        public Builder budgetRange(String budgetRange) {
            response.budgetRange = budgetRange;
            return this;
        }

        public Builder timeline(String timeline) {
            response.timeline = timeline;
            return this;
        }

        public Builder description(String description) {
            response.description = description;
            return this;
        }

        public Builder requiredFeatures(String requiredFeatures) {
            response.requiredFeatures = requiredFeatures;
            return this;
        }

        public Builder adminNote(String adminNote) {
            response.adminNote = adminNote;
            return this;
        }

        public Builder status(RequestStatus status) {
            response.status = status;
            return this;
        }

        public Builder deleted(Boolean deleted) {
            response.deleted = deleted;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            response.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            response.updatedAt = updatedAt;
            return this;
        }

        public ProjectRequestResponse build() {
            return response;
        }
    }

    public Long getId() {
        return id;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getClientName() {
        return clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public String getClientPhone() {
        return clientPhone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getBudgetRange() {
        return budgetRange;
    }

    public String getTimeline() {
        return timeline;
    }

    public String getDescription() {
        return description;
    }

    public String getRequiredFeatures() {
        return requiredFeatures;
    }

    public String getAdminNote() {
        return adminNote;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}