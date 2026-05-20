package com.agnivra.backend.request.dto;

import com.agnivra.backend.enums.RequestStatus;

public class RequestStatusUpdateRequest {

    private RequestStatus status;
    private String adminNote;

    public RequestStatusUpdateRequest() {
    }

    public RequestStatus getStatus() {
        return status;
    }

    public String getAdminNote() {
        return adminNote;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void setAdminNote(String adminNote) {
        this.adminNote = adminNote;
    }
}