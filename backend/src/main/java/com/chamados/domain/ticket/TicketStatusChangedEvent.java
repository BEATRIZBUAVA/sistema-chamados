package com.chamados.domain.ticket;

import com.chamados.domain.shared.DomainEvent;

import java.time.Instant;

public record TicketStatusChangedEvent(
        TicketId ticketId,
        String ticketTitle,
        String requesterId,
        TicketStatus from,
        TicketStatus to,
        String actorId,
        Instant occurredAt
) implements DomainEvent {
}
