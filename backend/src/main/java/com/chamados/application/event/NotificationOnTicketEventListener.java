package com.chamados.application.event;

import com.chamados.domain.comment.CommentAddedEvent;
import com.chamados.domain.comment.CommentType;
import com.chamados.domain.notification.NotificationFactory;
import com.chamados.domain.notification.NotificationRepository;
import com.chamados.domain.ticket.TicketAssignedEvent;
import com.chamados.domain.ticket.TicketCreatedEvent;
import com.chamados.domain.ticket.TicketStatusChangedEvent;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRepository;
import com.chamados.domain.user.UserRole;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Reacts to ticket domain events by creating in-app Notifications. Kept separate from
 * TicketServiceImpl (Observer pattern) so the service doesn't need to know notifications
 * exist at all - adding a future email channel means adding another listener, not touching
 * the service.
 */
@Component
public class NotificationOnTicketEventListener {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationOnTicketEventListener(NotificationRepository notificationRepository, UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    @EventListener
    public void on(TicketCreatedEvent event) {
        for (User staff : staffMembers()) {
            notificationRepository.save(
                    NotificationFactory.forTicketCreated(staff.id(), event.ticketId(), event.ticketTitle()));
        }
    }

    @EventListener
    public void on(TicketStatusChangedEvent event) {
        if (event.requesterId().equals(event.actorId())) {
            return;
        }
        notificationRepository.save(
                NotificationFactory.forStatusChanged(event.requesterId(), event.ticketId(), event.ticketTitle(),
                        event.from(), event.to()));
    }

    @EventListener
    public void on(CommentAddedEvent event) {
        if (event.comment().type() != CommentType.USER_MESSAGE) {
            return;
        }
        String authorId = event.comment().authorId();
        String recipientId = authorId.equals(event.ticketRequesterId())
                ? event.ticketAssigneeId()
                : event.ticketRequesterId();
        if (recipientId == null || recipientId.equals(authorId)) {
            return;
        }
        notificationRepository.save(
                NotificationFactory.forNewComment(recipientId, event.ticketId(), event.ticketTitle()));
    }

    @EventListener
    public void on(TicketAssignedEvent event) {
        notificationRepository.save(
                NotificationFactory.forAssigned(event.assigneeId(), event.ticketId(), event.ticketTitle()));
    }

    private java.util.List<User> staffMembers() {
        java.util.List<User> staff = new java.util.ArrayList<>(userRepository.findByRole(UserRole.TECHNICIAN));
        staff.addAll(userRepository.findByRole(UserRole.ADMIN));
        return staff;
    }
}
