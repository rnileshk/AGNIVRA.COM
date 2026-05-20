package com.agnivra.backend.auth.service;

import com.agnivra.backend.auth.dto.AuthResponse;
import com.agnivra.backend.auth.dto.LoginRequest;
import com.agnivra.backend.auth.dto.RegisterRequest;
import com.agnivra.backend.auth.entity.User;
import com.agnivra.backend.auth.repository.UserRepository;
import com.agnivra.backend.enums.Role;
import com.agnivra.backend.exception.DuplicateResourceException;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {

        String email = cleanEmail(request.getEmail());

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException(
                    "User already exists with email: " + email
            );
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(email);

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(Role.CLIENT);

        User savedUser = userRepository.save(user);

        String token =
                jwtService.generateToken(savedUser);

        return AuthResponse.builder()
                .token(token)
                .email(savedUser.getEmail())
                .fullName(savedUser.getFullName())
                .role(savedUser.getRole())
                .build();
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(
                        cleanEmail(request.getEmail())
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Invalid email or password"
                        )
                );

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatches) {
            throw new ResourceNotFoundException(
                    "Invalid email or password"
            );
        }

        String token =
                jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .build();
    }

    private String cleanEmail(String email) {

        if (email == null || email.isBlank()) {
            return null;
        }

        return email.trim().toLowerCase();
    }
}