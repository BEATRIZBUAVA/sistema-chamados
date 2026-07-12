package com.chamados.domain.sla;

import com.chamados.domain.ticket.TicketPriority;

import java.time.Duration;

/**
 * Strategy for how much time a ticket has to be resolved. Kept as an interface so the rule
 * (currently priority-based) can later vary by category, client contract, etc. without
 * touching TicketServiceImpl.
 */
public interface SlaPolicy {

    Duration resolutionDeadline(TicketPriority priority);
}
