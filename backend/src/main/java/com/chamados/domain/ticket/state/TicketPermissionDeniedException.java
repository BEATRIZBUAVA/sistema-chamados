package com.chamados.domain.ticket.state;

import com.chamados.domain.shared.DomainException;

public class TicketPermissionDeniedException extends DomainException {

    public TicketPermissionDeniedException(String action) {
        super("Usuario nao tem permissao para: " + action);
    }
}
