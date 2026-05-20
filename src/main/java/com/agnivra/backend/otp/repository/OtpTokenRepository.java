package com.agnivra.backend.otp.repository;

import com.agnivra.backend.otp.entity.OtpToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpTokenRepository extends JpaRepository<OtpToken, Long> {

    Optional<OtpToken> findTopByEmailAndPurposeAndUsedFalseOrderByCreatedAtDesc(
            String email,
            String purpose
    );

    void deleteByEmailAndPurpose(String email, String purpose);
}