package com.agnivra.backend.payment.service;

import com.agnivra.backend.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class PaymentIdGeneratorService {

    private final PaymentRepository paymentRepository;

    public PaymentIdGeneratorService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public String generatePaymentId() {
        long nextNumber = paymentRepository.count() + 1;

        return String.format(
                "AGN-PAY-%d-%04d",
                Year.now().getValue(),
                nextNumber
        );
    }
}