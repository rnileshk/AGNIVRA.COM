package com.agnivra.backend.project.dto;

import com.agnivra.backend.enums.ProjectStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProjectStatusUpdateRequest {

    @NotNull(message = "Project status is required")
    private ProjectStatus status;

    @Size(max = 1000, message = "Note cannot be more than 1000 characters")
    private String note;

    public ProjectStatusUpdateRequest() {
    }

    public ProjectStatusUpdateRequest(ProjectStatus status, String note) {
        this.status = status;
        this.note = note;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note != null ? note.trim() : null;
    }
}