package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;

public final class InProgressState implements TicketState {

    public static final InProgressState INSTANCE = new InProgressState();

    private InProgressState() {
    }

    @Override
    public TicketStatus status() {
        return TicketStatus.IN_PROGRESS;
    }

    @Override
    public TicketState resolve(User actor) {
        if (actor.role() != UserRole.TECHNICIAN && actor.role() != UserRole.ADMIN) {
            throw new TicketPermissionDeniedException("resolver o chamado");
        }
        return ResolvedState.INSTANCE;
    }

    @Override
    public TicketState close(User actor) {
        if (actor.role() != UserRole.ADMIN) {
            throw new TicketPermissionDeniedException("fechar um chamado em andamento");
        }
        return ClosedState.INSTANCE;
    }
}
