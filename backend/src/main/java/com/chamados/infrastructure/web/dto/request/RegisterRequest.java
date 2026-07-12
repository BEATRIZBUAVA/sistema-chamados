package com.chamados.infrastructure.web.dto.request;

import com.chamados.domain.user.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, message = "Senha deve ter ao menos 6 caracteres") String password,
        @NotNull UserRole role
) {
}
