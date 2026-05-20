package com.agnivra.backend.otp.service;

import com.agnivra.backend.email.service.EmailService;
import com.agnivra.backend.exception.BadRequestException;
import com.agnivra.backend.otp.entity.OtpToken;
import com.agnivra.backend.otp.repository.OtpTokenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class OtpTokenService {

    private static final String PURPOSE_PASSWORD_RESET = "PASSWORD_RESET";
    private static final String PURPOSE_LOGIN = "LOGIN";

    private final OtpTokenRepository otpTokenRepository;
    private final EmailService emailService;
    private final SecureRandom secureRandom = new SecureRandom();

    public OtpTokenService(
            OtpTokenRepository otpTokenRepository,
            EmailService emailService
    ) {
        this.otpTokenRepository = otpTokenRepository;
        this.emailService = emailService;
    }

    @Transactional
    public String sendPasswordResetOtp(String email) {
        return createAndSendOtp(email, PURPOSE_PASSWORD_RESET);
    }

    @Transactional
    public String sendLoginOtp(String email) {
        return createAndSendOtp(email, PURPOSE_LOGIN);
    }

    @Transactional
    public void verifyPasswordResetOtp(String email, String otp) {
        verifyOtp(email, otp, PURPOSE_PASSWORD_RESET);
    }

    @Transactional
    public void verifyLoginOtp(String email, String otp) {
        verifyOtp(email, otp, PURPOSE_LOGIN);
    }

    private String createAndSendOtp(String email, String purpose) {
        String cleanEmail = cleanEmail(email);

        otpTokenRepository.deleteByEmailAndPurpose(cleanEmail, purpose);

        String otp = generateOtp();

        OtpToken token = new OtpToken();
        token.setEmail(cleanEmail);
        token.setOtp(otp);
        token.setPurpose(purpose);
        token.setUsed(false);
        token.setExpiresAt(LocalDateTime.now().plusMinutes(10));

        otpTokenRepository.save(token);

        emailService.sendPasswordResetEmail(cleanEmail, otp);

        return "OTP sent successfully";
    }

    private void verifyOtp(String email, String otp, String purpose) {
        String cleanEmail = cleanEmail(email);

        OtpToken token = otpTokenRepository
                .findTopByEmailAndPurposeAndUsedFalseOrderByCreatedAtDesc(cleanEmail, purpose)
                .orElseThrow(() -> new BadRequestException("Invalid or expired OTP"));

        if (token.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("OTP has expired");
        }

        if (!token.getOtp().equals(otp)) {
            throw new BadRequestException("Invalid OTP");
        }

        token.setUsed(true);
        otpTokenRepository.save(token);
    }

    private String generateOtp() {
        return String.valueOf(100000 + secureRandom.nextInt(900000));
    }

    private String cleanEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new BadRequestException("Email is required");
        }

        return email.trim().toLowerCase();
    }
}