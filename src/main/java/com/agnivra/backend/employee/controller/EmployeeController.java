package com.agnivra.backend.employee.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.employee.dto.CreateEmployeeRequest;
import com.agnivra.backend.employee.dto.EmployeeResponse;
import com.agnivra.backend.employee.dto.EmployeeStatusUpdateRequest;
import com.agnivra.backend.employee.dto.UpdateEmployeeRequest;
import com.agnivra.backend.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Create Employee
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> createEmployee(
            @Valid @RequestBody CreateEmployeeRequest request
    ) {

        EmployeeResponse employee = employeeService.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.success(
                        "Employee created successfully",
                        employee
                )
        );
    }

    /**
     * Get All Employees
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<ApiResponse<Page<EmployeeResponse>>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<EmployeeResponse> employees =
                employeeService.getAllEmployees(pageable);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employees fetched successfully",
                        employees
                )
        );
    }

    /**
     * Logged-in Employee Profile
     */
    @GetMapping("/me")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getMyProfile() {

        EmployeeResponse employee =
                employeeService.getLoggedInEmployeeProfile();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee profile fetched successfully",
                        employee
                )
        );
    }

    /**
     * Update Logged-in Employee Profile
     */
    @PutMapping("/me")
    @PreAuthorize("hasRole('EMPLOYEE')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateMyProfile(
            @Valid @RequestBody UpdateEmployeeRequest request
    ) {

        EmployeeResponse employee =
                employeeService.updateLoggedInEmployeeProfile(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee profile updated successfully",
                        employee
                )
        );
    }

    /**
     * Get Employee By Employee ID
     */
    @GetMapping("/employee-id/{employeeId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','EMPLOYEE')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeByEmployeeId(
            @PathVariable String employeeId
    ) {

        EmployeeResponse employee =
                employeeService.getEmployeeByEmployeeId(employeeId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee fetched successfully",
                        employee
                )
        );
    }

    /**
     * Get Employee By Database ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployeeById(
            @PathVariable Long id
    ) {

        EmployeeResponse employee =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee fetched successfully",
                        employee
                )
        );
    }

    /**
     * Update Employee
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEmployeeRequest request
    ) {

        EmployeeResponse employee =
                employeeService.updateEmployee(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee updated successfully",
                        employee
                )
        );
    }

    /**
     * Update Employee Status
     */
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<EmployeeResponse>> updateEmployeeStatus(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeStatusUpdateRequest request
    ) {

        EmployeeResponse employee =
                employeeService.updateEmployeeStatus(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee status updated successfully",
                        employee
                )
        );
    }

    /**
     * Delete Employee
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(
            @PathVariable Long id
    ) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employee deleted successfully",
                        null
                )
        );
    }
}