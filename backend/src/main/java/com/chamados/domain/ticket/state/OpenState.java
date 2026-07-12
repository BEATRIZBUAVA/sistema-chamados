package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;

public final class OpenState implements TicketState {

    public static final OpenState INSTANCE = new OpenState();

    private OpenState() {
    }

    @Override
    public TicketStatus status() {
        return TicketStatus.OPEN;
    }

    @Override
    public TicketState start(User actor) {
        if (actor.role() != UserRole.TECHNICIAN && actor.role() != UserRole.ADMIN) {
            throw new TicketPermissionDeniedException("iniciar atendimento do chamado");
        }
        return InProgressState.INSTANCE;
    }

    @Override
    public TicketState close(User actor) {
        if (actor.role() != UserRole.ADMIN) {
            throw new TicketPermissionDeniedException("fechar um chamado ainda nao atendido");
        }
        return ClosedState.INSTANCE;
    }
}
