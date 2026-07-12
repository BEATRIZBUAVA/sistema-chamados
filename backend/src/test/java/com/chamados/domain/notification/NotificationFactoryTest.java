package com.chamados.domain.notification;

import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketStatus;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class NotificationFactoryTest {

    private final TicketId ticketId = TicketId.generate();
    private final String ticketTitle = "Impressora quebrada";

    @Test
    void buildsTicketCreatedNotificationForRecipient() {
        Notification notification = NotificationFactory.forTicketCreated("tech-1", ticketId, ticketTitle);

        assertThat(notification.recipientUserId()).isEqualTo("tech-1");
        assertThat(notification.type()).isEqualTo(NotificationType.TICKET_CREATED);
        assertThat(notification.message()).contains(ticketTitle);
        assertThat(notification.relatedTicketId()).isEqualTo(ticketId.value());
        assertThat(notification.read()).isFalse();
    }

    @Test
    void buildsStatusChangedNotificationMentioningBothStatuses() {
        Notification notification = NotificationFactory.forStatusChanged(
                "requester-1", ticketId, ticketTitle, TicketStatus.OPEN, TicketStatus.IN_PROGRESS);

        assertThat(notification.type()).isEqualTo(NotificationType.STATUS_CHANGED);
        assertThat(notification.message()).contains("Aberto").contains("Em andamento");
    }

    @Test
    void buildsNewCommentNotification() {
        Notification notification = NotificationFactory.forNewComment("requester-1", ticketId, ticketTitle);

        assertThat(notification.type()).isEqualTo(NotificationType.NEW_COMMENT);
        assertThat(notification.recipientUserId()).isEqualTo("requester-1");
    }

    @Test
    void buildsAssignedNotification() {
        Notification notification = NotificationFactory.forAssigned("tech-1", ticketId, ticketTitle);

        assertThat(notification.type()).isEqualTo(NotificationType.ASSIGNED);
        assertThat(notification.recipientUserId()).isEqualTo("tech-1");
    }
}
