package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;

/**
 * States are stateless singletons, so only the TicketStatus enum needs to be persisted;
 * this factory reconstitutes the matching TicketState instance when a Ticket is rehydrated.
 */
public final class TicketStateFactory {

    private TicketStateFactory() {
    }

    public static TicketState of(TicketStatus status) {
        return switch (status) {
            case OPEN -> OpenState.INSTANCE;
            case IN_PROGRESS -> InProgressState.INSTANCE;
            case RESOLVED -> ResolvedState.INSTANCE;
            case CLOSED -> ClosedState.INSTANCE;
        };
    }
}
