package com.agnivra.backend.admin.dto;

import com.agnivra.backend.enums.EmployeeStatus;
import com.agnivra.backend.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminEmployeeSummaryResponse {

    private Long id;
    private String employeeId;
    private String name;
    private String email;
    private String phone;
    private Role role;
    private String department;
    private String designation;
    private EmployeeStatus status;
    private LocalDateTime joiningDate;
    private LocalDateTime createdAt;
}