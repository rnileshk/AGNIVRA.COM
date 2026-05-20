package com.agnivra.backend.admin.service;

import com.agnivra.backend.admin.dto.DashboardStatsResponse;
import com.agnivra.backend.client.repository.ClientRepository;
import com.agnivra.backend.employee.repository.EmployeeRepository;
import com.agnivra.backend.enums.RequestStatus;
import com.agnivra.backend.project.repository.ProjectRepository;
import com.agnivra.backend.request.repository.ProjectRequestRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminDashboardService {

    private final ProjectRequestRepository projectRequestRepository;
    private final EmployeeRepository employeeRepository;
    private final ClientRepository clientRepository;
    private final ProjectRepository projectRepository;

    public AdminDashboardService(
            ProjectRequestRepository projectRequestRepository,
            EmployeeRepository employeeRepository,
            ClientRepository clientRepository,
            ProjectRepository projectRepository
    ) {
        this.projectRequestRepository = projectRequestRepository;
        this.employeeRepository = employeeRepository;
        this.clientRepository = clientRepository;
        this.projectRepository = projectRepository;
    }

    public DashboardStatsResponse getDashboardStats() {
        return DashboardStatsResponse.builder()
                .totalRequests(projectRequestRepository.count())
                .pendingRequests(projectRequestRepository.countByStatus(RequestStatus.PENDING))
                .acceptedRequests(projectRequestRepository.countByStatus(RequestStatus.ACCEPTED))
                .rejectedRequests(projectRequestRepository.countByStatus(RequestStatus.REJECTED))
                .totalEmployees(employeeRepository.count())
                .totalClients(clientRepository.count())
                .totalProjects(projectRepository.count())
                .build();
    }
}