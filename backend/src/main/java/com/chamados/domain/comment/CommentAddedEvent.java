package com.chamados.domain.comment;

import com.chamados.domain.shared.DomainEvent;
import com.chamados.domain.ticket.TicketId;

import java.time.Instant;

public record CommentAddedEvent(
        TicketId ticketId,
        String ticketTitle,
        String ticketRequesterId,
        String ticketAssigneeId,
        Comment comment,
        Instant occurredAt
) implements DomainEvent {
}
