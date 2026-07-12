package com.chamados.domain.ticket;

import com.chamados.domain.shared.DomainEvent;

import java.time.Instant;

public record TicketAssignedEvent(TicketId ticketId, String ticketTitle, String assigneeId, Instant occurredAt)
        implements DomainEvent {
}
