package com.chamados.domain.ticket;

import com.chamados.domain.shared.DomainException;
import com.chamados.domain.ticket.state.TicketPermissionDeniedException;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TicketTest {

    private User userWithRole(UserRole role) {
        return User.register("Someone", Email.of("someone@example.com"), Password.fromHash("hash"), role);
    }

    @Test
    void opensWithValidDataAndRaisesCreatedEvent() {
        Ticket ticket = Ticket.open("Impressora nao funciona", "Impressora do 3o andar nao liga",
                TicketPriority.HIGH, TicketCategory.HARDWARE, "requester-1", Duration.ofHours(24));

        assertThat(ticket.id()).isNotNull();
        assertThat(ticket.status()).isEqualTo(TicketStatus.OPEN);
        assertThat(ticket.dueDate()).isNotNull();
        assertThat(ticket.pendingEvents()).hasSize(1);
        assertThat(ticket.pendingEvents().get(0)).isInstanceOf(TicketCreatedEvent.class);
    }

    @Test
    void rejectsTooShortTitle() {
        assertThatThrownBy(() -> Ticket.open("Hi", "desc", TicketPriority.LOW, TicketCategory.OTHER,
                "requester-1", null))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void delegatesTransitionToCurrentStateAndRaisesEvent() {
        Ticket ticket = Ticket.open("Impressora nao funciona", "Descricao valida",
                TicketPriority.MEDIUM, TicketCategory.HARDWARE, "requester-1", null);
        ticket.clearPendingEvents();

        ticket.start(userWithRole(UserRole.TECHNICIAN));

        assertThat(ticket.status()).isEqualTo(TicketStatus.IN_PROGRESS);
        assertThat(ticket.pendingEvents()).hasSize(1);
        assertThat(ticket.pendingEvents().get(0)).isInstanceOf(TicketStatusChangedEvent.class);
    }

    @Test
    void invalidActorIsRejectedByUnderlyingState() {
        Ticket ticket = Ticket.open("Impressora nao funciona", "Descricao valida",
                TicketPriority.MEDIUM, TicketCategory.HARDWARE, "requester-1", null);

        assertThatThrownBy(() -> ticket.start(userWithRole(UserRole.CLIENT)))
                .isInstanceOf(TicketPermissionDeniedException.class);
        assertThat(ticket.status()).isEqualTo(TicketStatus.OPEN);
    }

    @Test
    void cannotAssignAfterClosed() {
        Ticket ticket = Ticket.open("Impressora nao funciona", "Descricao valida",
                TicketPriority.MEDIUM, TicketCategory.HARDWARE, "requester-1", null);
        User admin = userWithRole(UserRole.ADMIN);
        ticket.close(admin);

        assertThatThrownBy(() -> ticket.assignTo("tech-1")).isInstanceOf(DomainException.class);
    }
}
