package com.chamados.application.event;

import com.chamados.domain.shared.DomainEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Thin wrapper over Spring's ApplicationEventPublisher so the domain layer (Ticket,
 * AggregateRoot) never has to import Spring itself - it only accumulates plain DomainEvents,
 * and the application layer publishes them here once persistence has succeeded.
 */
@Component
public class TicketEventPublisher {

    private final ApplicationEventPublisher publisher;

    public TicketEventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void publishAll(List<DomainEvent> events) {
        events.forEach(publisher::publishEvent);
    }
}
