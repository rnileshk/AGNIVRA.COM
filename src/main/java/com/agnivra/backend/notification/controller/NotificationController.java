package com.agnivra.backend.notification.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.notification.dto.NotificationResponse;
import com.agnivra.backend.notification.service.NotificationService;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@PreAuthorize("isAuthenticated()")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService
    ) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<NotificationResponse>>>
    getNotifications(
            @RequestParam String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable =
                PageRequest.of(page, size);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Notifications fetched successfully",
                        notificationService.getNotifications(
                                email,
                                pageable
                        )
                )
        );
    }

    @GetMapping("/unread-count")
    public ResponseEntity<ApiResponse<Long>>
    getUnreadCount(
            @RequestParam String email
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Unread count fetched successfully",
                        notificationService.getUnreadCount(email)
                )
        );
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<String>>
    markAsRead(
            @PathVariable Long id
    ) {

        notificationService.markAsRead(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Notification marked as read",
                        "SUCCESS"
                )
        );
    }
}