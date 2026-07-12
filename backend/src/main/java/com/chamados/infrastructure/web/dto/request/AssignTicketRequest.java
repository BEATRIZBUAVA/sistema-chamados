package com.chamados.infrastructure.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AssignTicketRequest(@NotBlank String technicianId) {
}
