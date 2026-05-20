package com.agnivra.backend.employee.service;

import com.agnivra.backend.employee.dto.CreateEmployeeRequest;
import com.agnivra.backend.employee.dto.EmployeeResponse;
import com.agnivra.backend.employee.dto.EmployeeStatusUpdateRequest;
import com.agnivra.backend.employee.dto.UpdateEmployeeRequest;
import com.agnivra.backend.employee.entity.Employee;
import com.agnivra.backend.employee.repository.EmployeeRepository;
import com.agnivra.backend.enums.EmployeeStatus;
import com.agnivra.backend.enums.Role;
import com.agnivra.backend.exception.DuplicateResourceException;
import com.agnivra.backend.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeIdGeneratorService employeeIdGeneratorService;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            EmployeeIdGeneratorService employeeIdGeneratorService
    ) {
        this.employeeRepository = employeeRepository;
        this.employeeIdGeneratorService = employeeIdGeneratorService;
    }

    public EmployeeResponse createEmployee(CreateEmployeeRequest request) {

        String email = cleanEmail(request.getEmail());

        if (employeeRepository.existsByEmail(email)) {
            throw new DuplicateResourceException(
                    "Employee already exists with email: " + email
            );
        }

        if (request.getPhone() != null
                && !request.getPhone().isBlank()
                && employeeRepository.existsByPhone(request.getPhone())) {

            throw new DuplicateResourceException(
                    "Employee already exists with phone: " + request.getPhone()
            );
        }

        Employee employee = new Employee();

        employee.setEmployeeId(
                employeeIdGeneratorService.generateEmployeeId()
        );

        employee.setFullName(clean(request.getFullName()));
        employee.setEmail(email);
        employee.setPhone(clean(request.getPhone()));
        employee.setDepartment(clean(request.getDepartment()));
        employee.setDesignation(clean(request.getDesignation()));

        employee.setRole(Role.EMPLOYEE);
        employee.setStatus(EmployeeStatus.ACTIVE);

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToResponse(savedEmployee);
    }

    @Transactional(readOnly = true)
    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {

        return employeeRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long id) {

        return mapToResponse(
                findEmployeeEntityById(id)
        );
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeByEmployeeId(String employeeId) {

        Employee employee = employeeRepository
                .findByEmployeeId(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with employee ID: " + employeeId
                        )
                );

        return mapToResponse(employee);
    }

    public EmployeeResponse updateEmployee(
            Long id,
            UpdateEmployeeRequest request
    ) {

        Employee employee = findEmployeeEntityById(id);

        updateEmployeeFields(employee, request);

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    public EmployeeResponse updateEmployeeStatus(
            Long id,
            EmployeeStatusUpdateRequest request
    ) {

        Employee employee = findEmployeeEntityById(id);

        employee.setStatus(request.getStatus());

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = findEmployeeEntityById(id);

        employeeRepository.delete(employee);
    }

    @Transactional(readOnly = true)
    public EmployeeResponse getLoggedInEmployeeProfile() {

        String email = getLoggedInEmail();

        Employee employee = employeeRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee profile not found with email: " + email
                        )
                );

        return mapToResponse(employee);
    }

    public EmployeeResponse updateLoggedInEmployeeProfile(
            UpdateEmployeeRequest request
    ) {

        String email = getLoggedInEmail();

        Employee employee = employeeRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee profile not found with email: " + email
                        )
                );

        updateEmployeeFields(employee, request);

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    @Transactional(readOnly = true)
    public Employee findEmployeeEntityById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + id
                        )
                );
    }

    private void updateEmployeeFields(
            Employee employee,
            UpdateEmployeeRequest request
    ) {

        if (request.getFullName() != null
                && !request.getFullName().isBlank()) {

            employee.setFullName(
                    clean(request.getFullName())
            );
        }

        if (request.getEmail() != null
                && !request.getEmail().isBlank()) {

            String newEmail =
                    cleanEmail(request.getEmail());

            if (!newEmail.equalsIgnoreCase(employee.getEmail())
                    && employeeRepository.existsByEmail(newEmail)) {

                throw new DuplicateResourceException(
                        "Employee already exists with email: " + newEmail
                );
            }

            employee.setEmail(newEmail);
        }

        if (request.getPhone() != null
                && !request.getPhone().isBlank()) {

            employee.setPhone(
                    clean(request.getPhone())
            );
        }

        if (request.getDepartment() != null
                && !request.getDepartment().isBlank()) {

            employee.setDepartment(
                    clean(request.getDepartment())
            );
        }

        if (request.getDesignation() != null
                && !request.getDesignation().isBlank()) {

            employee.setDesignation(
                    clean(request.getDesignation())
            );
        }
    }

    private EmployeeResponse mapToResponse(Employee employee) {

        return EmployeeResponse.builder()
                .id(employee.getId())
                .employeeId(employee.getEmployeeId())
                .fullName(employee.getFullName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .role(employee.getRole())
                .department(employee.getDepartment())
                .designation(employee.getDesignation())
                .address(employee.getAddress())
                .status(employee.getStatus())
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }

    private String clean(String value) {

        return value == null
                ? null
                : value.trim();
    }

    private String cleanEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Email is required"
            );
        }

        return email.trim().toLowerCase();
    }

    private String getLoggedInEmail() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null
                || authentication.getName() == null) {

            throw new ResourceNotFoundException(
                    "Logged-in employee not found"
            );
        }

        return authentication.getName();
    }
}