package com.chamados.domain.shared;

import java.time.Instant;

/**
 * Marker for something meaningful that happened to an aggregate. Published by the
 * application layer after persistence succeeds, and reacted to by Observer-style listeners.
 */
public interface DomainEvent {

    Instant occurredAt();
}
