package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OpenStateTest {

    private final OpenState state = OpenState.INSTANCE;

    private User userWithRole(UserRole role) {
        return User.register("Someone", Email.of("someone@example.com"), Password.fromHash("hash"), role);
    }

    @Test
    void statusIsOpen() {
        assertThat(state.status()).isEqualTo(TicketStatus.OPEN);
    }

    @Test
    void technicianCanStartAttendance() {
        TicketState next = state.start(userWithRole(UserRole.TECHNICIAN));
        assertThat(next.status()).isEqualTo(TicketStatus.IN_PROGRESS);
    }

    @Test
    void adminCanStartAttendance() {
        TicketState next = state.start(userWithRole(UserRole.ADMIN));
        assertThat(next.status()).isEqualTo(TicketStatus.IN_PROGRESS);
    }

    @Test
    void clientCannotStartAttendance() {
        assertThatThrownBy(() -> state.start(userWithRole(UserRole.CLIENT)))
                .isInstanceOf(TicketPermissionDeniedException.class);
    }

    @Test
    void adminCanCloseWithoutAttendance() {
        TicketState next = state.close(userWithRole(UserRole.ADMIN));
        assertThat(next.status()).isEqualTo(TicketStatus.CLOSED);
    }

    @Test
    void technicianCannotCloseWithoutAttendance() {
        assertThatThrownBy(() -> state.close(userWithRole(UserRole.TECHNICIAN)))
                .isInstanceOf(TicketPermissionDeniedException.class);
    }

    @Test
    void cannotResolveDirectlyFromOpen() {
        assertThatThrownBy(() -> state.resolve(userWithRole(UserRole.ADMIN)))
                .isInstanceOf(InvalidTicketTransitionException.class);
    }

    @Test
    void cannotReopenFromOpen() {
        assertThatThrownBy(() -> state.reopen(userWithRole(UserRole.ADMIN)))
                .isInstanceOf(InvalidTicketTransitionException.class);
    }
}
