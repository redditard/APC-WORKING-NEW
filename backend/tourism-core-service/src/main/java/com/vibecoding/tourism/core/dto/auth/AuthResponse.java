package com.vibecoding.tourism.core.dto.auth;

import java.util.Set;

import com.vibecoding.tourism.core.model.UserRole;

public record AuthResponse(
        String token,
        String userId,
        String email,
        Set<UserRole> roles) {
}
