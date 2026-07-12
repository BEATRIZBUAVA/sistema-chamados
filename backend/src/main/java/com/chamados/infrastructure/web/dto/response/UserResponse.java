package com.chamados.infrastructure.web.dto.response;

import com.chamados.domain.user.UserRole;

public record UserResponse(String id, String name, String email, UserRole role) {
}
