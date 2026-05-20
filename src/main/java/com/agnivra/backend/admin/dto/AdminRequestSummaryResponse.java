package com.agnivra.backend.admin.dto;

import com.agnivra.backend.enums.RequestStatus;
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
public class AdminRequestSummaryResponse {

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
    private RequestStatus status;
    private LocalDateTime createdAt;
}