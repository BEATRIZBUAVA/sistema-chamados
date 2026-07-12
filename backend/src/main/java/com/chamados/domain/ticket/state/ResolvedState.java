package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.User;

public final class ResolvedState implements TicketState {

    public static final ResolvedState INSTANCE = new ResolvedState();

    private ResolvedState() {
    }

    @Override
    public TicketStatus status() {
        return TicketStatus.RESOLVED;
    }

    @Override
    public TicketState reopen(User actor) {
        return InProgressState.INSTANCE;
    }

    @Override
    public TicketState close(User actor) {
        return ClosedState.INSTANCE;
    }
}
