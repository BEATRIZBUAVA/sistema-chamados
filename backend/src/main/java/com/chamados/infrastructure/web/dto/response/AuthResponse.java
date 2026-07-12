package com.chamados.infrastructure.web.dto.response;

public record AuthResponse(String token, UserResponse user) {
}
