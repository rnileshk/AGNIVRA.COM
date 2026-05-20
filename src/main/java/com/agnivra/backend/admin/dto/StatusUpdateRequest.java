package com.agnivra.backend.admin.dto;

import com.agnivra.backend.enums.RequestStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusUpdateRequest {

    @NotNull(message = "Status is required")
    private RequestStatus status;

    @Size(max = 1000, message = "Admin note cannot exceed 1000 characters")
    private String adminNote;
}