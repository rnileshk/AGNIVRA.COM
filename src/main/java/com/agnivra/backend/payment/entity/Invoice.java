package com.agnivra.backend.payment.entity;

import com.agnivra.backend.common.BaseEntity;
import com.agnivra.backend.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "invoices",
        indexes = {
                @Index(name = "idx_invoice_id", columnList = "invoiceId"),
                @Index(name = "idx_invoice_client_id", columnList = "clientId"),
                @Index(name = "idx_invoice_project_id", columnList = "projectId"),
                @Index(name = "idx_invoice_status", columnList = "status")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Invoice extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
     Example:
     AGN-INV-2026-0001
    */
    @Column(nullable = false, unique = true, length = 50)
    private String invoiceId;

    private Long clientId;

    private Long projectId;

    @Column(length = 50)
    private String requestId;

    @Column(nullable = false, length = 150)
    private String clientName;

    @Column(nullable = false, length = 150)
    private String clientEmail;

    @Column(length = 20)
    private String clientPhone;

    @Column(nullable = false, length = 200)
    private String projectTitle;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subTotal;

    @Column(precision = 12, scale = 2)
    private BigDecimal taxAmount;

    @Column(precision = 12, scale = 2)
    private BigDecimal serviceCharge;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal grandTotal;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal paidAmount;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal dueAmount;

    @Column(length = 30)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus status;

    private LocalDateTime invoiceDate;

    private LocalDateTime dueDate;

    @Column(length = 500)
    private String notes;

    @Column(length = 500)
    private String termsAndConditions;

    @PrePersist
    public void prePersist() {
        if (currency == null || currency.isBlank()) {
            currency = "INR";
        }

        if (taxAmount == null) {
            taxAmount = BigDecimal.ZERO;
        }

        if (serviceCharge == null) {
            serviceCharge = BigDecimal.ZERO;
        }

        if (paidAmount == null) {
            paidAmount = BigDecimal.ZERO;
        }

        if (subTotal != null) {
            grandTotal = subTotal.add(taxAmount).add(serviceCharge);
            dueAmount = grandTotal.subtract(paidAmount);
        }

        if (status == null) {
            status = PaymentStatus.PENDING;
        }

        if (invoiceDate == null) {
            invoiceDate = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void preUpdate() {
        if (subTotal != null && taxAmount != null && serviceCharge != null && paidAmount != null) {
            grandTotal = subTotal.add(taxAmount).add(serviceCharge);
            dueAmount = grandTotal.subtract(paidAmount);
        }
    }
}