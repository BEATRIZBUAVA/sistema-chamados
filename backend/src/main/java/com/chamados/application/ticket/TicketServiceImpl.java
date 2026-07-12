package com.chamados.application.ticket;

import com.chamados.application.event.TicketEventPublisher;
import com.chamados.domain.shared.DomainException;
import com.chamados.domain.sla.SlaPolicy;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketCategory;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketPriority;
import com.chamados.domain.ticket.TicketRepository;
import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.User;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orchestrates ticket use cases: loads the aggregate, delegates the actual rule-checking to
 * Ticket/TicketState (State pattern) and SlaPolicy (Strategy), persists through the
 * TicketRepository port, then publishes whatever domain events the aggregate accumulated
 * (Observer pattern) so listeners can react (notifications, history) without this class
 * knowing they exist.
 */
@Service
public class TicketServiceImpl {

    private final TicketRepository ticketRepository;
    private final TicketEventPublisher eventPublisher;
    private final SlaPolicy slaPolicy;

    public TicketServiceImpl(TicketRepository ticketRepository, TicketEventPublisher eventPublisher, SlaPolicy slaPolicy) {
        this.ticketRepository = ticketRepository;
        this.eventPublisher = eventPublisher;
        this.slaPolicy = slaPolicy;
    }

    public Ticket create(String title, String description, TicketPriority priority, TicketCategory category, String requesterId) {
        Ticket ticket = Ticket.open(title, description, priority, category, requesterId,
                slaPolicy.resolutionDeadline(priority));
        return persistAndPublish(ticket);
    }

    public Ticket getById(TicketId id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new DomainException("Chamado nao encontrado: " + id));
    }

    public List<Ticket> listAll() {
        return ticketRepository.findAll();
    }

    public List<Ticket> listByRequester(String requesterId) {
        return ticketRepository.findByRequesterId(requesterId);
    }

    public List<Ticket> listByAssignee(String assigneeId) {
        return ticketRepository.findByAssigneeId(assigneeId);
    }

    public List<Ticket> listByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status);
    }

    public Ticket start(TicketId id, User actor) {
        Ticket ticket = getById(id);
        ticket.start(actor);
        return persistAndPublish(ticket);
    }

    public Ticket resolve(TicketId id, User actor) {
        Ticket ticket = getById(id);
        ticket.resolve(actor);
        return persistAndPublish(ticket);
    }

    public Ticket reopen(TicketId id, User actor) {
        Ticket ticket = getById(id);
        ticket.reopen(actor);
        return persistAndPublish(ticket);
    }

    public Ticket close(TicketId id, User actor) {
        Ticket ticket = getById(id);
        ticket.close(actor);
        return persistAndPublish(ticket);
    }

    public Ticket assign(TicketId id, String technicianId) {
        Ticket ticket = getById(id);
        ticket.assignTo(technicianId);
        return persistAndPublish(ticket);
    }

    private Ticket persistAndPublish(Ticket ticket) {
        Ticket saved = ticketRepository.save(ticket);
        eventPublisher.publishAll(ticket.pendingEvents());
        ticket.clearPendingEvents();
        return saved;
    }
}
