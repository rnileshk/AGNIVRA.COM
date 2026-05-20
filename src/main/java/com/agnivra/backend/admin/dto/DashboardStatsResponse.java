package com.agnivra.backend.admin.dto;

public class DashboardStatsResponse {

    private long totalRequests;
    private long pendingRequests;
    private long acceptedRequests;
    private long rejectedRequests;
    private long totalEmployees;
    private long totalClients;
    private long totalProjects;

    public DashboardStatsResponse() {
    }

    public DashboardStatsResponse(
            long totalRequests,
            long pendingRequests,
            long acceptedRequests,
            long rejectedRequests,
            long totalEmployees,
            long totalClients,
            long totalProjects
    ) {
        this.totalRequests = totalRequests;
        this.pendingRequests = pendingRequests;
        this.acceptedRequests = acceptedRequests;
        this.rejectedRequests = rejectedRequests;
        this.totalEmployees = totalEmployees;
        this.totalClients = totalClients;
        this.totalProjects = totalProjects;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private long totalRequests;
        private long pendingRequests;
        private long acceptedRequests;
        private long rejectedRequests;
        private long totalEmployees;
        private long totalClients;
        private long totalProjects;

        public Builder totalRequests(long totalRequests) {
            this.totalRequests = totalRequests;
            return this;
        }

        public Builder pendingRequests(long pendingRequests) {
            this.pendingRequests = pendingRequests;
            return this;
        }

        public Builder acceptedRequests(long acceptedRequests) {
            this.acceptedRequests = acceptedRequests;
            return this;
        }

        public Builder rejectedRequests(long rejectedRequests) {
            this.rejectedRequests = rejectedRequests;
            return this;
        }

        public Builder totalEmployees(long totalEmployees) {
            this.totalEmployees = totalEmployees;
            return this;
        }

        public Builder totalClients(long totalClients) {
            this.totalClients = totalClients;
            return this;
        }

        public Builder totalProjects(long totalProjects) {
            this.totalProjects = totalProjects;
            return this;
        }

        public DashboardStatsResponse build() {
            return new DashboardStatsResponse(
                    totalRequests,
                    pendingRequests,
                    acceptedRequests,
                    rejectedRequests,
                    totalEmployees,
                    totalClients,
                    totalProjects
            );
        }
    }

    public long getTotalRequests() {
        return totalRequests;
    }

    public long getPendingRequests() {
        return pendingRequests;
    }

    public long getAcceptedRequests() {
        return acceptedRequests;
    }

    public long getRejectedRequests() {
        return rejectedRequests;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public long getTotalClients() {
        return totalClients;
    }

    public long getTotalProjects() {
        return totalProjects;
    }
}