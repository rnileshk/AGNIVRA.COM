package com.agnivra.backend.admin.dto;

import com.agnivra.backend.enums.AccountStatus;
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
public class AdminClientSummaryResponse {

    private Long id;
    private String clientId;
    private String name;
    private String email;
    private String phone;
    private String companyName;
    private AccountStatus accountStatus;
    private long totalRequests;
    private long totalProjects;
    private LocalDateTime createdAt;
}