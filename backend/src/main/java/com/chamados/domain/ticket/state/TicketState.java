package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.User;

/**
 * State pattern: each TicketStatus has a corresponding stateless implementation that knows
 * which transitions are valid from it and who may trigger them. Ticket delegates every status
 * change here instead of branching on the enum itself, so adding a new rule means adding/editing
 * one state class rather than touching a growing if/switch in the aggregate or the service.
 */
public interface TicketState {

    TicketStatus status();

    default TicketState start(User actor) {
        throw new InvalidTicketTransitionException(status(), "iniciar atendimento");
    }

    default TicketState resolve(User actor) {
        throw new InvalidTicketTransitionException(status(), "resolver");
    }

    default TicketState reopen(User actor) {
        throw new InvalidTicketTransitionException(status(), "reabrir");
    }

    default TicketState close(User actor) {
        throw new InvalidTicketTransitionException(status(), "fechar");
    }
}
