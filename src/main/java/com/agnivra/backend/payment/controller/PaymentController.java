package com.agnivra.backend.payment.controller;

import com.agnivra.backend.common.ApiResponse;
import com.agnivra.backend.enums.PaymentStatus;
import com.agnivra.backend.payment.dto.CreatePaymentRequest;
import com.agnivra.backend.payment.dto.PaymentResponse;
import com.agnivra.backend.payment.service.PaymentService;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/payments")
@PreAuthorize("hasRole('ADMIN')")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(
            PaymentService paymentService
    ) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> createPayment(
            @RequestBody CreatePaymentRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(
                                "Payment created successfully",
                                paymentService.createPayment(request)
                        )
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<PaymentResponse>>> getAllPayments(
            @RequestParam(required = false) PaymentStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);

        Page<PaymentResponse> payments =
                status == null
                        ? paymentService.getAllPayments(pageable)
                        : paymentService.getPaymentsByStatus(status, pageable);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payments fetched successfully",
                        payments
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payment fetched successfully",
                        paymentService.getPaymentById(id)
                )
        );
    }

    @GetMapping("/payment-id/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentByPaymentId(
            @PathVariable String paymentId
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payment fetched successfully",
                        paymentService.getPaymentByPaymentId(paymentId)
                )
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<PaymentResponse>> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status
    ) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payment status updated successfully",
                        paymentService.updatePaymentStatus(id, status)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePayment(
            @PathVariable Long id
    ) {
        paymentService.deletePayment(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Payment deleted successfully",
                        null
                )
        );
    }
}