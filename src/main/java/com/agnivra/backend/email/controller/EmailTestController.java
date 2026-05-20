package com.agnivra.backend.email.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.email.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailTestController {

    private final EmailService emailService;

    public EmailTestController(
            EmailService emailService
    ) {
        this.emailService = emailService;
    }

    @PostMapping("/test")
    public ResponseEntity<ApiResponse<String>>
    sendTestEmail(
            @RequestParam String to
    ) {

        emailService.sendSimpleEmail(
                to,
                "Agnivra Email Test",
                "<h2>Email Working Successfully ✅</h2>"
        );

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Test email sent successfully",
                        to
                )
        );
    }
}