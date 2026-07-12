package com.chamados.domain.notification;

import java.time.Instant;
import java.util.Objects;

public final class Notification {

    private final String id;
    private final String recipientUserId;
    private final NotificationType type;
    private final String message;
    private final String relatedTicketId;
    private boolean read;
    private final Instant createdAt;

    private Notification(String id, String recipientUserId, NotificationType type, String message,
                          String relatedTicketId, boolean read, Instant createdAt) {
        this.id = id;
        this.recipientUserId = recipientUserId;
        this.type = type;
        this.message = message;
        this.relatedTicketId = relatedTicketId;
        this.read = read;
        this.createdAt = createdAt;
    }

    public static Notification create(String recipientUserId, NotificationType type, String message, String relatedTicketId) {
        Objects.requireNonNull(recipientUserId, "destinatario e obrigatorio");
        Objects.requireNonNull(type, "tipo da notificacao e obrigatorio");
        return new Notification(null, recipientUserId, type, message, relatedTicketId, false, Instant.now());
    }

    public static Notification rehydrate(String id, String recipientUserId, NotificationType type, String message,
                                          String relatedTicketId, boolean read, Instant createdAt) {
        return new Notification(id, recipientUserId, type, message, relatedTicketId, read, createdAt);
    }

    public void markAsRead() {
        this.read = true;
    }

    public String id() {
        return id;
    }

    public String recipientUserId() {
        return recipientUserId;
    }

    public NotificationType type() {
        return type;
    }

    public String message() {
        return message;
    }

    public String relatedTicketId() {
        return relatedTicketId;
    }

    public boolean read() {
        return read;
    }

    public Instant createdAt() {
        return createdAt;
    }
}
