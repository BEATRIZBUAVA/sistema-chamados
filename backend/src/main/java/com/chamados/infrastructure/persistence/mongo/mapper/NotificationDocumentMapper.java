package com.chamados.infrastructure.persistence.mongo.mapper;

import com.chamados.domain.notification.Notification;
import com.chamados.domain.notification.NotificationType;
import com.chamados.infrastructure.persistence.mongo.document.NotificationDocument;

public final class NotificationDocumentMapper {

    private NotificationDocumentMapper() {
    }

    public static NotificationDocument toDocument(Notification notification) {
        return new NotificationDocument(
                notification.id(),
                notification.recipientUserId(),
                notification.type().name(),
                notification.message(),
                notification.relatedTicketId(),
                notification.read(),
                notification.createdAt()
        );
    }

    public static Notification toDomain(NotificationDocument document) {
        return Notification.rehydrate(
                document.getId(),
                document.getRecipientUserId(),
                NotificationType.valueOf(document.getType()),
                document.getMessage(),
                document.getRelatedTicketId(),
                document.isRead(),
                document.getCreatedAt()
        );
    }
}
