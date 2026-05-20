package com.agnivra.backend.audit.dto;

import java.time.LocalDateTime;

public class AuditLogResponse {

    private Long id;
    private String action;
    private String performedBy;
    private String entityName;
    private String entityId;
    private String details;
    private String ipAddress;
    private LocalDateTime createdAt;

    public AuditLogResponse() {
    }

    public AuditLogResponse(
            Long id,
            String action,
            String performedBy,
            String entityName,
            String entityId,
            String details,
            String ipAddress,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.action = action;
        this.performedBy = performedBy;
        this.entityName = entityName;
        this.entityId = entityId;
        this.details = details;
        this.ipAddress = ipAddress;
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private Long id;
        private String action;
        private String performedBy;
        private String entityName;
        private String entityId;
        private String details;
        private String ipAddress;
        private LocalDateTime createdAt;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder action(String action) {
            this.action = action;
            return this;
        }

        public Builder performedBy(String performedBy) {
            this.performedBy = performedBy;
            return this;
        }

        public Builder entityName(String entityName) {
            this.entityName = entityName;
            return this;
        }

        public Builder entityId(String entityId) {
            this.entityId = entityId;
            return this;
        }

        public Builder details(String details) {
            this.details = details;
            return this;
        }

        public Builder ipAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public AuditLogResponse build() {
            return new AuditLogResponse(
                    id,
                    action,
                    performedBy,
                    entityName,
                    entityId,
                    details,
                    ipAddress,
                    createdAt
            );
        }
    }

    public Long getId() {
        return id;
    }

    public String getAction() {
        return action;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public String getEntityName() {
        return entityName;
    }

    public String getEntityId() {
        return entityId;
    }

    public String getDetails() {
        return details;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}