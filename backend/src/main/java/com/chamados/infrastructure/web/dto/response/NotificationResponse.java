package com.chamados.infrastructure.web.dto.response;

import com.chamados.domain.notification.NotificationType;

import java.time.Instant;

public record NotificationResponse(
        String id,
        NotificationType type,
        String message,
        String relatedTicketId,
        boolean read,
        Instant createdAt
) {
}
