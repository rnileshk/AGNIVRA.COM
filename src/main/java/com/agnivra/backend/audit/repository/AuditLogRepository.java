package com.agnivra.backend.audit.repository;

import com.agnivra.backend.audit.entity.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository
        extends JpaRepository<AuditLog, Long> {

    Page<AuditLog> findByActionContainingIgnoreCase(
            String action,
            Pageable pageable
    );

    Page<AuditLog> findByPerformedByContainingIgnoreCase(
            String performedBy,
            Pageable pageable
    );

    Page<AuditLog> findByEntityNameContainingIgnoreCase(
            String entityName,
            Pageable pageable
    );
}