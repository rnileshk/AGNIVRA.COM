package com.agnivra.backend.auth.dto;

import com.agnivra.backend.enums.Role;

public class AuthResponse {

    private String token;
    private String email;
    private String fullName;
    private Role role;

    public AuthResponse() {
    }

    public AuthResponse(
            String token,
            String email,
            String fullName,
            Role role
    ) {
        this.token = token;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private String token;
        private String email;
        private String fullName;
        private Role role;

        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public AuthResponse build() {
            return new AuthResponse(
                    token,
                    email,
                    fullName,
                    role
            );
        }
    }

    public String getToken() {
        return token;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public Role getRole() {
        return role;
    }
}