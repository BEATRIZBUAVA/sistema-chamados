package com.chamados.infrastructure.web.mapper;

import com.chamados.domain.notification.Notification;
import com.chamados.infrastructure.web.dto.response.NotificationResponse;

public final class NotificationWebMapper {

    private NotificationWebMapper() {
    }

    public static NotificationResponse toResponse(Notification notification) {
        return new NotificationResponse(
                notification.id(),
                notification.type(),
                notification.message(),
                notification.relatedTicketId(),
                notification.read(),
                notification.createdAt()
        );
    }
}
