package com.agnivra.backend.employee.dto;

import com.agnivra.backend.enums.EmployeeStatus;

public class EmployeeStatusUpdateRequest {

    private EmployeeStatus status;

    public EmployeeStatusUpdateRequest() {
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public void setStatus(EmployeeStatus status) {
        this.status = status;
    }
}