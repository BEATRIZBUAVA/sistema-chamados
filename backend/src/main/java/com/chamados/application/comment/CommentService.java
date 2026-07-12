package com.chamados.application.comment;

import com.chamados.application.event.TicketEventPublisher;
import com.chamados.domain.comment.Comment;
import com.chamados.domain.shared.DomainException;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketRepository;
import com.chamados.domain.user.User;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private final TicketRepository ticketRepository;
    private final TicketEventPublisher eventPublisher;

    public CommentService(TicketRepository ticketRepository, TicketEventPublisher eventPublisher) {
        this.ticketRepository = ticketRepository;
        this.eventPublisher = eventPublisher;
    }

    public Ticket addComment(TicketId ticketId, User author, String text) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new DomainException("Chamado nao encontrado: " + ticketId));
        ticket.addComment(Comment.userMessage(author.id(), author.role(), text));
        Ticket saved = ticketRepository.save(ticket);
        eventPublisher.publishAll(ticket.pendingEvents());
        ticket.clearPendingEvents();
        return saved;
    }
}
