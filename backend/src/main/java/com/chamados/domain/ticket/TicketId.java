package com.chamados.domain.ticket;

import java.util.Objects;
import java.util.UUID;

public final class TicketId {

    private final String value;

    private TicketId(String value) {
        this.value = value;
    }

    public static TicketId of(String value) {
        Objects.requireNonNull(value, "id do ticket nao pode ser nulo");
        return new TicketId(value);
    }

    /**
     * Generated in the domain (not left to the database) so a brand-new Ticket can raise a
     * TicketCreatedEvent carrying its real id before it is ever persisted.
     */
    public static TicketId generate() {
        return new TicketId(UUID.randomUUID().toString());
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TicketId ticketId)) return false;
        return value.equals(ticketId.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
