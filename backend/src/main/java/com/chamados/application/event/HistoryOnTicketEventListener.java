package com.chamados.application.event;

import com.chamados.domain.comment.Comment;
import com.chamados.domain.ticket.TicketRepository;
import com.chamados.domain.ticket.TicketStatusChangedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Appends a SYSTEM_EVENT comment to the ticket's timeline whenever its status changes, so the
 * timeline doubles as an audit trail without a separate "history" collection. Split from
 * TicketServiceImpl (Observer pattern) so the service's job stays "apply the transition",
 * not "and also remember to log it".
 */
@Component
public class HistoryOnTicketEventListener {

    private final TicketRepository ticketRepository;

    public HistoryOnTicketEventListener(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @EventListener
    public void on(TicketStatusChangedEvent event) {
        ticketRepository.findById(event.ticketId()).ifPresent(ticket -> {
            String text = "Status alterado de " + label(event.from()) + " para " + label(event.to());
            ticket.addComment(Comment.systemEvent(text));
            ticketRepository.save(ticket);
            ticket.clearPendingEvents();
        });
    }

    private String label(com.chamados.domain.ticket.TicketStatus status) {
        return switch (status) {
            case OPEN -> "Aberto";
            case IN_PROGRESS -> "Em andamento";
            case RESOLVED -> "Resolvido";
            case CLOSED -> "Fechado";
        };
    }
}
