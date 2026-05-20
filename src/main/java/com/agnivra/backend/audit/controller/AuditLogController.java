package com.agnivra.backend.audit.controller;

import com.agnivra.backend.audit.dto.AuditLogResponse;
import com.agnivra.backend.audit.service.AuditLogService;
import com.agnivra.backend.common.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/audit-logs")
@PreAuthorize("hasRole('ADMIN')")
public class AuditLogController {

    private final AuditLogService auditLogService;

    public AuditLogController(
            AuditLogService auditLogService
    ) {
        this.auditLogService = auditLogService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<AuditLogResponse>>>
    getAllLogs(
            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        Page<AuditLogResponse> logs =
                auditLogService.getAllLogs(pageable);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Audit logs fetched successfully",
                        logs
                )
        );
    }
}