package com.agnivra.backend.admin.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.employee.dto.CreateEmployeeRequest;
import com.agnivra.backend.employee.dto.EmployeeResponse;
import com.agnivra.backend.employee.dto.EmployeeStatusUpdateRequest;
import com.agnivra.backend.employee.dto.UpdateEmployeeRequest;
import com.agnivra.backend.employee.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/employees")
@PreAuthorize("hasRole('ADMIN')")
public class AdminEmployeeController {

    private final EmployeeService employeeService;

    public AdminEmployeeController(
            EmployeeService employeeService
    ) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>>
    createEmployee(
            @RequestBody CreateEmployeeRequest request
    ) {

        EmployeeResponse employee =
                employeeService.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                "Employee created successfully",
                                employee
                        )
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<EmployeeResponse>>>
    getAllEmployees(
            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        Page<EmployeeResponse> employees =
                employeeService.getAllEmployees(pageable);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Employees fetched successfully",
                        employees
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>>
    getEmployeeById(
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

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>>
    updateEmployee(
            @PathVariable Long id,
            @RequestBody UpdateEmployeeRequest request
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

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<EmployeeResponse>>
    updateEmployeeStatus(
            @PathVariable Long id,
            @RequestBody EmployeeStatusUpdateRequest request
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

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>
    deleteEmployee(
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