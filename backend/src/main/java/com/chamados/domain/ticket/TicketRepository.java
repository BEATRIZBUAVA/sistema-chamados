package com.chamados.domain.ticket;

import java.util.List;
import java.util.Optional;

public interface TicketRepository {

    Ticket save(Ticket ticket);

    Optional<Ticket> findById(TicketId id);

    List<Ticket> findAll();

    List<Ticket> findByRequesterId(String requesterId);

    List<Ticket> findByAssigneeId(String assigneeId);

    List<Ticket> findByStatus(TicketStatus status);
}
