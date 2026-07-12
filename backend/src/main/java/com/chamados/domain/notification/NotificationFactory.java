package com.chamados.domain.notification;

import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketStatus;

/**
 * Centralizes how a Notification's message is worded for each event type, so listeners just
 * decide *who* should be notified and hand the rest off here instead of duplicating string
 * formatting across the codebase. Takes the plain fields carried by the domain events rather
 * than a full Ticket, so listeners don't need to reload the aggregate just to build a message.
 */
public final class NotificationFactory {

    private NotificationFactory() {
    }

    public static Notification forTicketCreated(String recipientUserId, TicketId ticketId, String ticketTitle) {
        String message = "Novo chamado aberto: \"" + ticketTitle + "\"";
        return Notification.create(recipientUserId, NotificationType.TICKET_CREATED, message, ticketId.value());
    }

    public static Notification forStatusChanged(String recipientUserId, TicketId ticketId, String ticketTitle,
                                                 TicketStatus from, TicketStatus to) {
        String message = "Chamado \"" + ticketTitle + "\" mudou de " + label(from) + " para " + label(to);
        return Notification.create(recipientUserId, NotificationType.STATUS_CHANGED, message, ticketId.value());
    }

    public static Notification forNewComment(String recipientUserId, TicketId ticketId, String ticketTitle) {
        String message = "Novo comentario no chamado \"" + ticketTitle + "\"";
        return Notification.create(recipientUserId, NotificationType.NEW_COMMENT, message, ticketId.value());
    }

    public static Notification forAssigned(String recipientUserId, TicketId ticketId, String ticketTitle) {
        String message = "Voce foi designado para o chamado \"" + ticketTitle + "\"";
        return Notification.create(recipientUserId, NotificationType.ASSIGNED, message, ticketId.value());
    }

    private static String label(TicketStatus status) {
        return switch (status) {
            case OPEN -> "Aberto";
            case IN_PROGRESS -> "Em andamento";
            case RESOLVED -> "Resolvido";
            case CLOSED -> "Fechado";
        };
    }
}
