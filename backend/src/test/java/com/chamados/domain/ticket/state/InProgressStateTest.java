package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InProgressStateTest {

    private final InProgressState state = InProgressState.INSTANCE;

    private User userWithRole(UserRole role) {
        return User.register("Someone", Email.of("someone@example.com"), Password.fromHash("hash"), role);
    }

    @Test
    void statusIsInProgress() {
        assertThat(state.status()).isEqualTo(TicketStatus.IN_PROGRESS);
    }

    @Test
    void technicianCanResolve() {
        TicketState next = state.resolve(userWithRole(UserRole.TECHNICIAN));
        assertThat(next.status()).isEqualTo(TicketStatus.RESOLVED);
    }

    @Test
    void clientCannotResolve() {
        assertThatThrownBy(() -> state.resolve(userWithRole(UserRole.CLIENT)))
                .isInstanceOf(TicketPermissionDeniedException.class);
    }

    @Test
    void adminCanForceClose() {
        TicketState next = state.close(userWithRole(UserRole.ADMIN));
        assertThat(next.status()).isEqualTo(TicketStatus.CLOSED);
    }

    @Test
    void technicianCannotForceClose() {
        assertThatThrownBy(() -> state.close(userWithRole(UserRole.TECHNICIAN)))
                .isInstanceOf(TicketPermissionDeniedException.class);
    }

    @Test
    void cannotStartAgainFromInProgress() {
        assertThatThrownBy(() -> state.start(userWithRole(UserRole.TECHNICIAN)))
                .isInstanceOf(InvalidTicketTransitionException.class);
    }

    @Test
    void cannotReopenFromInProgress() {
        assertThatThrownBy(() -> state.reopen(userWithRole(UserRole.TECHNICIAN)))
                .isInstanceOf(InvalidTicketTransitionException.class);
    }
}
