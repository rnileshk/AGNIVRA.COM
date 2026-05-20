package com.agnivra.backend.payment.service;

import com.agnivra.backend.enums.PaymentStatus;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.payment.dto.CreatePaymentRequest;
import com.agnivra.backend.payment.dto.PaymentResponse;
import com.agnivra.backend.payment.entity.Payment;
import com.agnivra.backend.payment.repository.PaymentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentIdGeneratorService paymentIdGeneratorService;

    public PaymentService(
            PaymentRepository paymentRepository,
            PaymentIdGeneratorService paymentIdGeneratorService
    ) {
        this.paymentRepository = paymentRepository;
        this.paymentIdGeneratorService = paymentIdGeneratorService;
    }

    public PaymentResponse createPayment(CreatePaymentRequest request) {
        Payment payment = new Payment();

        payment.setPaymentId(paymentIdGeneratorService.generatePaymentId());
        payment.setInvoiceId(clean(request.getInvoiceId()));
        payment.setClientEmail(cleanEmail(request.getClientEmail()));
        payment.setClientName(clean(request.getClientName()));
        payment.setAmount(request.getAmount());
        payment.setMethod(clean(request.getMethod()));
        payment.setTransactionId(clean(request.getTransactionId()));
        payment.setStatus(PaymentStatus.PENDING);

        return mapToResponse(paymentRepository.save(payment));
    }

    public Page<PaymentResponse> getAllPayments(Pageable pageable) {
        return paymentRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public Page<PaymentResponse> getPaymentsByStatus(
            PaymentStatus status,
            Pageable pageable
    ) {
        return paymentRepository.findByStatus(status, pageable)
                .map(this::mapToResponse);
    }

    public Page<PaymentResponse> getPaymentsByClientEmail(
            String clientEmail,
            Pageable pageable
    ) {
        return paymentRepository.findByClientEmail(
                        cleanEmail(clientEmail),
                        pageable
                )
                .map(this::mapToResponse);
    }

    public PaymentResponse getPaymentById(Long id) {
        return mapToResponse(findPaymentEntityById(id));
    }

    public PaymentResponse getPaymentByPaymentId(String paymentId) {
        Payment payment = paymentRepository.findByPaymentId(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found with payment ID: " + paymentId
                        )
                );

        return mapToResponse(payment);
    }

    public PaymentResponse updatePaymentStatus(
            Long id,
            PaymentStatus status
    ) {
        Payment payment = findPaymentEntityById(id);
        payment.setStatus(status);

        return mapToResponse(paymentRepository.save(payment));
    }

    public void deletePayment(Long id) {
        paymentRepository.delete(findPaymentEntityById(id));
    }

    private Payment findPaymentEntityById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found with id: " + id
                        )
                );
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .paymentId(payment.getPaymentId())
                .invoiceId(payment.getInvoiceId())
                .clientEmail(payment.getClientEmail())
                .clientName(payment.getClientName())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .method(payment.getMethod())
                .transactionId(payment.getTransactionId())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }

    private String clean(String value) {
        return value == null ? null : value.trim();
    }

    private String cleanEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }
}