package com.chamados.domain.shared;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base for aggregates that raise domain events. The aggregate stays free of any
 * messaging/Spring dependency: it just accumulates events, and the application layer is
 * responsible for publishing them (via TicketEventPublisher) once persistence succeeds and
 * then clearing them.
 */
public abstract class AggregateRoot {

    private final List<DomainEvent> pendingEvents = new ArrayList<>();

    protected void raise(DomainEvent event) {
        pendingEvents.add(event);
    }

    public List<DomainEvent> pendingEvents() {
        return Collections.unmodifiableList(pendingEvents);
    }

    public void clearPendingEvents() {
        pendingEvents.clear();
    }
}
