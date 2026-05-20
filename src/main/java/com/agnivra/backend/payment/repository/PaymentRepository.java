package com.agnivra.backend.payment.repository;

import com.agnivra.backend.enums.PaymentStatus;
import com.agnivra.backend.payment.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByPaymentId(String paymentId);

    Page<Payment> findByStatus(PaymentStatus status, Pageable pageable);

    Page<Payment> findByClientEmail(String clientEmail, Pageable pageable);

    boolean existsByPaymentId(String paymentId);

    long countByStatus(PaymentStatus status);
}