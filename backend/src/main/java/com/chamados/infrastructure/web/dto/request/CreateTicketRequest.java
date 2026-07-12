package com.chamados.infrastructure.web.dto.request;

import com.chamados.domain.ticket.TicketCategory;
import com.chamados.domain.ticket.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTicketRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull TicketPriority priority,
        @NotNull TicketCategory category
) {
}
