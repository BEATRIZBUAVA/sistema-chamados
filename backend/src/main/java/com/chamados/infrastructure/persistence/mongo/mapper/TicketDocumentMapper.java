package com.chamados.infrastructure.persistence.mongo.mapper;

import com.chamados.domain.comment.Comment;
import com.chamados.domain.comment.CommentType;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketCategory;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketPriority;
import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.UserRole;
import com.chamados.infrastructure.persistence.mongo.document.CommentDocument;
import com.chamados.infrastructure.persistence.mongo.document.TicketDocument;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public final class TicketDocumentMapper {

    private TicketDocumentMapper() {
    }

    public static TicketDocument toDocument(Ticket ticket) {
        List<CommentDocument> comments = ticket.comments().stream()
                .map(TicketDocumentMapper::toDocument)
                .collect(Collectors.toList());

        return new TicketDocument(
                ticket.id().value(),
                ticket.title(),
                ticket.description(),
                ticket.status().name(),
                ticket.priority().name(),
                ticket.category().name(),
                ticket.requesterId(),
                ticket.assigneeId(),
                ticket.createdAt(),
                ticket.updatedAt(),
                ticket.closedAt(),
                ticket.dueDate(),
                comments
        );
    }

    public static Ticket toDomain(TicketDocument document) {
        List<Comment> comments = document.getComments().stream()
                .map(TicketDocumentMapper::toDomain)
                .collect(Collectors.toList());

        return Ticket.rehydrate(
                TicketId.of(document.getId()),
                document.getTitle(),
                document.getDescription(),
                TicketStatus.valueOf(document.getStatus()),
                TicketPriority.valueOf(document.getPriority()),
                TicketCategory.valueOf(document.getCategory()),
                document.getRequesterId(),
                document.getAssigneeId(),
                document.getCreatedAt(),
                document.getUpdatedAt(),
                document.getClosedAt(),
                document.getDueDate(),
                comments
        );
    }

    private static CommentDocument toDocument(Comment comment) {
        String id = comment.id() != null ? comment.id() : UUID.randomUUID().toString();
        String authorRole = comment.authorRole() != null ? comment.authorRole().name() : null;
        return new CommentDocument(id, comment.authorId(), authorRole, comment.text(), comment.type().name(), comment.createdAt());
    }

    private static Comment toDomain(CommentDocument document) {
        UserRole authorRole = document.getAuthorRole() != null ? UserRole.valueOf(document.getAuthorRole()) : null;
        return Comment.rehydrate(
                document.getId(),
                document.getAuthorId(),
                authorRole,
                document.getText(),
                CommentType.valueOf(document.getType()),
                document.getCreatedAt()
        );
    }
}
