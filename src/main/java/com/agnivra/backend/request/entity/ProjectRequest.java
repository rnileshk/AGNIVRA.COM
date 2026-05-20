package com.agnivra.backend.request.entity;

import com.agnivra.backend.common.BaseEntity;
import com.agnivra.backend.enums.RequestStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "project_requests")
public class ProjectRequest extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String requestId;

    private String clientName;

    private String clientEmail;

    private String clientPhone;

    private String companyName;

    private String projectTitle;

    private String serviceType;

    private String budgetRange;

    private String timeline;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String requiredFeatures;

    @Column(columnDefinition = "TEXT")
    private String adminNote;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    private Boolean deleted = false;

    public ProjectRequest() {
    }

    @PrePersist
    public void prePersist() {

        if (this.status == null) {
            this.status = RequestStatus.PENDING;
        }

        if (this.deleted == null) {
            this.deleted = false;
        }
    }

    public void markAccepted(String adminNote) {
        this.status = RequestStatus.ACCEPTED;
        this.adminNote = adminNote;
    }

    public void markRejected(String adminNote) {
        this.status = RequestStatus.REJECTED;
        this.adminNote = adminNote;
    }

    public void updateStatus(RequestStatus status, String adminNote) {
        this.status = status;
        this.adminNote = adminNote;
    }

    public void softDelete() {
        this.deleted = true;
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public void setClientPhone(String clientPhone) {
        this.clientPhone = clientPhone;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setBudgetRange(String budgetRange) {
        this.budgetRange = budgetRange;
    }

    public void setTimeline(String timeline) {
        this.timeline = timeline;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRequiredFeatures(String requiredFeatures) {
        this.requiredFeatures = requiredFeatures;
    }

    public void setAdminNote(String adminNote) {
        this.adminNote = adminNote;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }
}