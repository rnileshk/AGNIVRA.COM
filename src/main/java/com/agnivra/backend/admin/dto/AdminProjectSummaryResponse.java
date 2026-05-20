package com.agnivra.backend.admin.dto;

import com.agnivra.backend.enums.ProjectStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminProjectSummaryResponse {

    private Long id;
    private String projectId;
    private String projectTitle;
    private String clientName;
    private String clientEmail;
    private ProjectStatus status;
    private BigDecimal budget;
    private LocalDateTime startDate;
    private LocalDateTime deadline;
    private LocalDateTime createdAt;
}