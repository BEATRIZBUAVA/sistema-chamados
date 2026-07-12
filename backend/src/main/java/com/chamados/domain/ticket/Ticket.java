package com.chamados.domain.ticket;

import com.chamados.domain.comment.Comment;
import com.chamados.domain.comment.CommentAddedEvent;
import com.chamados.domain.shared.AggregateRoot;
import com.chamados.domain.shared.DomainException;
import com.chamados.domain.ticket.state.TicketState;
import com.chamados.domain.ticket.state.TicketStateFactory;
import com.chamados.domain.user.User;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Aggregate root. Status can only change through start/resolve/reopen/close, each of which
 * delegates the "is this allowed" question to the current TicketState (State pattern) instead
 * of branching on the enum here.
 */
public class Ticket extends AggregateRoot {

    private final TicketId id;
    private final String title;
    private final String description;
    private TicketState state;
    private final TicketPriority priority;
    private final TicketCategory category;
    private final String requesterId;
    private String assigneeId;
    private final Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant dueDate;
    private final List<Comment> comments;

    private Ticket(TicketId id, String title, String description, TicketState state,
                    TicketPriority priority, TicketCategory category, String requesterId,
                    String assigneeId, Instant createdAt, Instant updatedAt, Instant closedAt,
                    Instant dueDate, List<Comment> comments) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.state = state;
        this.priority = priority;
        this.category = category;
        this.requesterId = requesterId;
        this.assigneeId = assigneeId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.closedAt = closedAt;
        this.dueDate = dueDate;
        this.comments = new ArrayList<>(comments);
    }

    public static Ticket open(String title, String description, TicketPriority priority,
                               TicketCategory category, String requesterId, Duration slaDuration) {
        if (title == null || title.isBlank() || title.length() < 3) {
            throw new DomainException("Titulo do chamado deve ter ao menos 3 caracteres");
        }
        if (description == null || description.isBlank()) {
            throw new DomainException("Descricao do chamado nao pode ser vazia");
        }
        Objects.requireNonNull(priority, "prioridade e obrigatoria");
        Objects.requireNonNull(category, "categoria e obrigatoria");
        Objects.requireNonNull(requesterId, "solicitante e obrigatorio");

        Instant now = Instant.now();
        Instant dueDate = slaDuration == null ? null : now.plus(slaDuration);
        Ticket ticket = new Ticket(TicketId.generate(), title, description, com.chamados.domain.ticket.state.OpenState.INSTANCE,
                priority, category, requesterId, null, now, now, null, dueDate, List.of());
        ticket.raise(new TicketCreatedEvent(ticket.id, title, requesterId, now));
        return ticket;
    }

    public static Ticket rehydrate(TicketId id, String title, String description, TicketStatus status,
                                    TicketPriority priority, TicketCategory category, String requesterId,
                                    String assigneeId, Instant createdAt, Instant updatedAt, Instant closedAt,
                                    Instant dueDate, List<Comment> comments) {
        return new Ticket(id, title, description, TicketStateFactory.of(status), priority, category,
                requesterId, assigneeId, createdAt, updatedAt, closedAt, dueDate, comments);
    }

    public void start(User actor) {
        transition(state.start(actor), actor);
    }

    public void resolve(User actor) {
        transition(state.resolve(actor), actor);
    }

    public void reopen(User actor) {
        transition(state.reopen(actor), actor);
    }

    public void close(User actor) {
        transition(state.close(actor), actor);
    }

    private void transition(TicketState newState, User actor) {
        TicketStatus previous = this.state.status();
        this.state = newState;
        this.updatedAt = Instant.now();
        if (newState.status() == TicketStatus.CLOSED) {
            this.closedAt = this.updatedAt;
        }
        raise(new TicketStatusChangedEvent(id, title, requesterId, previous, newState.status(), actor.id(), updatedAt));
    }

    public void addComment(Comment comment) {
        this.comments.add(comment);
        this.updatedAt = Instant.now();
        raise(new CommentAddedEvent(id, title, requesterId, assigneeId, comment, updatedAt));
    }

    public void assignTo(String technicianId) {
        if (state.status() == TicketStatus.CLOSED) {
            throw new DomainException("Nao e possivel atribuir um chamado fechado");
        }
        this.assigneeId = technicianId;
        this.updatedAt = Instant.now();
        raise(new TicketAssignedEvent(id, title, technicianId, updatedAt));
    }

    public TicketId id() {
        return id;
    }

    public String title() {
        return title;
    }

    public String description() {
        return description;
    }

    public TicketStatus status() {
        return state.status();
    }

    public TicketPriority priority() {
        return priority;
    }

    public TicketCategory category() {
        return category;
    }

    public String requesterId() {
        return requesterId;
    }

    public String assigneeId() {
        return assigneeId;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    public Instant closedAt() {
        return closedAt;
    }

    public Instant dueDate() {
        return dueDate;
    }

    public List<Comment> comments() {
        return Collections.unmodifiableList(comments);
    }
}
