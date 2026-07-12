package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;

/**
 * Terminal state: no transitions are allowed out of it, so every method falls back to the
 * interface's default (throwing InvalidTicketTransitionException).
 */
public final class ClosedState implements TicketState {

    public static final ClosedState INSTANCE = new ClosedState();

    private ClosedState() {
    }

    @Override
    public TicketStatus status() {
        return TicketStatus.CLOSED;
    }
}
