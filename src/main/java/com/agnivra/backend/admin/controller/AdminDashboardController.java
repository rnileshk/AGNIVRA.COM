package com.agnivra.backend.admin.controller;

import com.agnivra.backend.admin.dto.DashboardStatsResponse;
import com.agnivra.backend.admin.service.AdminDashboardService;
import com.agnivra.backend.common.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/dashboard")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(
            AdminDashboardService adminDashboardService
    ) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<DashboardStatsResponse>>
    getDashboardStats() {

        DashboardStatsResponse response =
                adminDashboardService.getDashboardStats();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Dashboard stats fetched successfully",
                        response
                )
        );
    }
}