package com.agnivra.backend.audit.service;

import com.agnivra.backend.audit.dto.AuditLogResponse;
import com.agnivra.backend.audit.entity.AuditLog;
import com.agnivra.backend.audit.repository.AuditLogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(
            AuditLogRepository auditLogRepository
    ) {
        this.auditLogRepository = auditLogRepository;
    }

    public void createAuditLog(
            String action,
            String performedBy,
            String entityName,
            String entityId,
            String details,
            String ipAddress
    ) {

        AuditLog auditLog = new AuditLog();

        auditLog.setAction(action);
        auditLog.setPerformedBy(performedBy);
        auditLog.setEntityName(entityName);
        auditLog.setEntityId(entityId);
        auditLog.setDetails(details);
        auditLog.setIpAddress(ipAddress);

        auditLogRepository.save(auditLog);
    }

    public Page<AuditLogResponse> getAllLogs(
            Pageable pageable
    ) {

        return auditLogRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    private AuditLogResponse mapToResponse(
            AuditLog auditLog
    ) {

        return AuditLogResponse.builder()
                .id(auditLog.getId())
                .action(auditLog.getAction())
                .performedBy(auditLog.getPerformedBy())
                .entityName(auditLog.getEntityName())
                .entityId(auditLog.getEntityId())
                .details(auditLog.getDetails())
                .ipAddress(auditLog.getIpAddress())
                .createdAt(auditLog.getCreatedAt())
                .build();
    }
}