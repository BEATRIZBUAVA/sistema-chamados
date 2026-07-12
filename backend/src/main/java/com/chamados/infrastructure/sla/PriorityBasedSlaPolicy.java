package com.chamados.infrastructure.sla;

import com.chamados.domain.sla.SlaPolicy;
import com.chamados.domain.ticket.TicketPriority;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class PriorityBasedSlaPolicy implements SlaPolicy {

    @Override
    public Duration resolutionDeadline(TicketPriority priority) {
        return switch (priority) {
            case URGENT -> Duration.ofHours(4);
            case HIGH -> Duration.ofHours(24);
            case MEDIUM -> Duration.ofHours(48);
            case LOW -> Duration.ofDays(5);
        };
    }
}
