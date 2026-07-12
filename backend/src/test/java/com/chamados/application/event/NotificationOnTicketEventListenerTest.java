package com.chamados.application.event;

import com.chamados.domain.comment.Comment;
import com.chamados.domain.comment.CommentAddedEvent;
import com.chamados.domain.notification.Notification;
import com.chamados.domain.notification.NotificationRepository;
import com.chamados.domain.notification.NotificationType;
import com.chamados.domain.ticket.TicketCreatedEvent;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.ticket.TicketStatusChangedEvent;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRepository;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationOnTicketEventListenerTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    private NotificationOnTicketEventListener listener;

    @BeforeEach
    void setUp() {
        listener = new NotificationOnTicketEventListener(notificationRepository, userRepository);
        lenient().when(notificationRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
    }

    private User technician() {
        return User.rehydrate("tech-1", "Tech", Email.of("tech@example.com"), Password.fromHash("hash"),
                UserRole.TECHNICIAN, Instant.now());
    }

    @Test
    void ticketCreatedNotifiesAllTechniciansAndAdmins() {
        when(userRepository.findByRole(UserRole.TECHNICIAN)).thenReturn(List.of(technician()));
        when(userRepository.findByRole(UserRole.ADMIN)).thenReturn(List.of());

        TicketId ticketId = TicketId.generate();
        listener.on(new TicketCreatedEvent(ticketId, "Impressora quebrada", "requester-1", Instant.now()));

        ArgumentCaptor<Notification> captor = ArgumentCaptor.forClass(Notification.class);
        verify(notificationRepository).save(captor.capture());
        assertThat(captor.getValue().type()).isEqualTo(NotificationType.TICKET_CREATED);
    }

    @Test
    void statusChangedNotifiesRequesterUnlessRequesterWasTheActor() {
        TicketId ticketId = TicketId.generate();
        listener.on(new TicketStatusChangedEvent(ticketId, "Impressora quebrada", "requester-1",
                TicketStatus.OPEN, TicketStatus.IN_PROGRESS, "tech-1", Instant.now()));

        ArgumentCaptor<Notification> captor = ArgumentCaptor.forClass(Notification.class);
        verify(notificationRepository).save(captor.capture());
        assertThat(captor.getValue().recipientUserId()).isEqualTo("requester-1");
    }

    @Test
    void statusChangedSkipsNotificationWhenActorIsTheRequester() {
        TicketId ticketId = TicketId.generate();
        listener.on(new TicketStatusChangedEvent(ticketId, "Impressora quebrada", "requester-1",
                TicketStatus.RESOLVED, TicketStatus.CLOSED, "requester-1", Instant.now()));

        verify(notificationRepository, never()).save(any());
    }

    @Test
    void newCommentFromTechnicianNotifiesRequester() {
        Comment comment = Comment.userMessage("tech-1", UserRole.TECHNICIAN, "Estou olhando");
        TicketId ticketId = TicketId.generate();
        listener.on(new CommentAddedEvent(ticketId, "Impressora quebrada", "requester-1", "tech-1", comment, Instant.now()));

        ArgumentCaptor<Notification> captor = ArgumentCaptor.forClass(Notification.class);
        verify(notificationRepository).save(captor.capture());
        assertThat(captor.getValue().recipientUserId()).isEqualTo("requester-1");
        assertThat(captor.getValue().type()).isEqualTo(NotificationType.NEW_COMMENT);
    }

    @Test
    void newCommentFromRequesterNotifiesAssignee() {
        Comment comment = Comment.userMessage("requester-1", UserRole.CLIENT, "Alguma novidade?");
        TicketId ticketId = TicketId.generate();
        listener.on(new CommentAddedEvent(ticketId, "Impressora quebrada", "requester-1", "tech-1", comment, Instant.now()));

        ArgumentCaptor<Notification> captor = ArgumentCaptor.forClass(Notification.class);
        verify(notificationRepository).save(captor.capture());
        assertThat(captor.getValue().recipientUserId()).isEqualTo("tech-1");
    }
}
