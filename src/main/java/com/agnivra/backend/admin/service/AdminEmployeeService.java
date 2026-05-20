package com.agnivra.backend.admin.service;

import com.agnivra.backend.email.service.EmailService;
import com.agnivra.backend.employee.dto.CreateEmployeeRequest;
import com.agnivra.backend.employee.dto.EmployeeResponse;
import com.agnivra.backend.employee.dto.UpdateEmployeeRequest;
import com.agnivra.backend.employee.entity.Employee;
import com.agnivra.backend.employee.repository.EmployeeRepository;
import com.agnivra.backend.employee.service.EmployeeIdGeneratorService;
import com.agnivra.backend.enums.EmployeeStatus;
import com.agnivra.backend.enums.Role;
import com.agnivra.backend.exception.DuplicateResourceException;
import com.agnivra.backend.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AdminEmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeIdGeneratorService employeeIdGeneratorService;
    private final EmailService emailService;

    public AdminEmployeeService(
            EmployeeRepository employeeRepository,
            EmployeeIdGeneratorService employeeIdGeneratorService,
            EmailService emailService
    ) {
        this.employeeRepository = employeeRepository;
        this.employeeIdGeneratorService = employeeIdGeneratorService;
        this.emailService = emailService;
    }

    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {
        String email = cleanEmail(request.getEmail());

        if (employeeRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Employee already exists with email: " + email);
        }

        Employee employee = new Employee();

        employee.setEmployeeId(employeeIdGeneratorService.generateEmployeeId());
        employee.setFullName(clean(request.getFullName()));
        employee.setEmail(email);
        employee.setPhone(clean(request.getPhone()));
        employee.setDepartment(clean(request.getDepartment()));
        employee.setDesignation(clean(request.getDesignation()));
        employee.setRole(Role.EMPLOYEE);
        employee.setStatus(EmployeeStatus.ACTIVE);

        Employee savedEmployee = employeeRepository.save(employee);

        emailService.sendEmployeeCredentialsEmail(
                savedEmployee.getEmail(),
                savedEmployee.getFullName(),
                "Password setup will be shared separately"
        );

        return mapToResponse(savedEmployee);
    }

    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public EmployeeResponse getEmployeeById(Long id) {
        return mapToResponse(getEmployeeEntity(id));
    }

    public EmployeeResponse updateEmployee(Long id, UpdateEmployeeRequest request) {
        Employee employee = getEmployeeEntity(id);

        if (request.getFullName() != null && !request.getFullName().isBlank()) {
            employee.setFullName(clean(request.getFullName()));
        }

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            String newEmail = cleanEmail(request.getEmail());

            if (!newEmail.equalsIgnoreCase(employee.getEmail())
                    && employeeRepository.existsByEmail(newEmail)) {
                throw new DuplicateResourceException("Employee already exists with email: " + newEmail);
            }

            employee.setEmail(newEmail);
        }

        if (request.getPhone() != null && !request.getPhone().isBlank()) {
            employee.setPhone(clean(request.getPhone()));
        }

        if (request.getDepartment() != null && !request.getDepartment().isBlank()) {
            employee.setDepartment(clean(request.getDepartment()));
        }

        if (request.getDesignation() != null && !request.getDesignation().isBlank()) {
            employee.setDesignation(clean(request.getDesignation()));
        }

        return mapToResponse(employeeRepository.save(employee));
    }

    public EmployeeResponse updateEmployeeStatus(Long id, EmployeeStatus status) {
        Employee employee = getEmployeeEntity(id);
        employee.setStatus(status);

        return mapToResponse(employeeRepository.save(employee));
    }

    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeEntity(id);
        employeeRepository.delete(employee);
    }

    private Employee getEmployeeEntity(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .employeeId(employee.getEmployeeId())
                .fullName(employee.getFullName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .department(employee.getDepartment())
                .designation(employee.getDesignation())
                .role(employee.getRole())
                .status(employee.getStatus())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }

    private String clean(String value) {
        return value == null ? null : value.trim();
    }

    private String cleanEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        return email.trim().toLowerCase();
    }
}