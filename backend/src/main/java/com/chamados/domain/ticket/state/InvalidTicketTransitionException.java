package com.chamados.domain.ticket.state;

import com.chamados.domain.shared.DomainException;
import com.chamados.domain.ticket.TicketStatus;

public class InvalidTicketTransitionException extends DomainException {

    public InvalidTicketTransitionException(TicketStatus from, String action) {
        super("Nao e possivel executar '" + action + "' a partir do status " + from);
    }

    public InvalidTicketTransitionException(String message) {
        super(message);
    }
}
