package com.vibecoding.tourism.core.dto.auth;

import java.util.Set;

import com.vibecoding.tourism.core.model.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min = 8, max = 64) String password,
        @NotBlank String fullName,
        String phoneNumber,
        Set<UserRole> roles) {

    public Set<UserRole> roles() {
        if (roles == null || roles.isEmpty()) {
            return Set.of(UserRole.TOURIST);
        }
        return roles;
    }
}
