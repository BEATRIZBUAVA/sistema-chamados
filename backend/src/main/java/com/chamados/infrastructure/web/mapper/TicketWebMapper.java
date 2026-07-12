package com.chamados.infrastructure.web.mapper;

import com.chamados.domain.comment.Comment;
import com.chamados.domain.ticket.Ticket;
import com.chamados.infrastructure.web.dto.response.CommentResponse;
import com.chamados.infrastructure.web.dto.response.TicketResponse;

import java.util.List;
import java.util.stream.Collectors;

public final class TicketWebMapper {

    private TicketWebMapper() {
    }

    public static TicketResponse toResponse(Ticket ticket, String requesterName, String assigneeName) {
        List<CommentResponse> comments = ticket.comments().stream()
                .map(TicketWebMapper::toResponse)
                .collect(Collectors.toList());

        return new TicketResponse(
                ticket.id().value(),
                ticket.title(),
                ticket.description(),
                ticket.status(),
                ticket.priority(),
                ticket.category(),
                ticket.requesterId(),
                requesterName,
                ticket.assigneeId(),
                assigneeName,
                ticket.createdAt(),
                ticket.updatedAt(),
                ticket.closedAt(),
                ticket.dueDate(),
                comments
        );
    }

    private static CommentResponse toResponse(Comment comment) {
        return new CommentResponse(comment.id(), comment.authorId(), comment.authorRole(), comment.text(),
                comment.type(), comment.createdAt());
    }
}
