package com.chamados.domain.ticket;

import com.chamados.domain.shared.DomainEvent;

import java.time.Instant;

public record TicketCreatedEvent(TicketId ticketId, String ticketTitle, String requesterId, Instant occurredAt)
        implements DomainEvent {
}
