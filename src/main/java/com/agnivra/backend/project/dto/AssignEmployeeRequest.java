package com.agnivra.backend.project.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class AssignEmployeeRequest {

    @NotEmpty(message = "At least one employee ID is required")
    private List<Long> employeeIds;

    public AssignEmployeeRequest() {
    }

    public AssignEmployeeRequest(List<Long> employeeIds) {
        this.employeeIds = employeeIds;
    }

    public List<Long> getEmployeeIds() {
        return employeeIds;
    }

    public void setEmployeeIds(List<Long> employeeIds) {
        this.employeeIds = employeeIds;
    }
}