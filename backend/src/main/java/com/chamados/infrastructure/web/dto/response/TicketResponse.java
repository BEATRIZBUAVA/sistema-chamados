package com.chamados.infrastructure.web.dto.response;

import com.chamados.domain.ticket.TicketCategory;
import com.chamados.domain.ticket.TicketPriority;
import com.chamados.domain.ticket.TicketStatus;

import java.time.Instant;
import java.util.List;

public record TicketResponse(
        String id,
        String title,
        String description,
        TicketStatus status,
        TicketPriority priority,
        TicketCategory category,
        String requesterId,
        String requesterName,
        String assigneeId,
        String assigneeName,
        Instant createdAt,
        Instant updatedAt,
        Instant closedAt,
        Instant dueDate,
        List<CommentResponse> comments
) {
}
