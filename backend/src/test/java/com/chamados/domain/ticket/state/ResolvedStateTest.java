package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ResolvedStateTest {

    private final ResolvedState state = ResolvedState.INSTANCE;

    private User userWithRole(UserRole role) {
        return User.register("Someone", Email.of("someone@example.com"), Password.fromHash("hash"), role);
    }

    @Test
    void statusIsResolved() {
        assertThat(state.status()).isEqualTo(TicketStatus.RESOLVED);
    }

    @Test
    void anyActorCanClose() {
        assertThat(state.close(userWithRole(UserRole.CLIENT)).status()).isEqualTo(TicketStatus.CLOSED);
        assertThat(state.close(userWithRole(UserRole.TECHNICIAN)).status()).isEqualTo(TicketStatus.CLOSED);
    }

    @Test
    void anyActorCanReopen() {
        assertThat(state.reopen(userWithRole(UserRole.CLIENT)).status()).isEqualTo(TicketStatus.IN_PROGRESS);
        assertThat(state.reopen(userWithRole(UserRole.TECHNICIAN)).status()).isEqualTo(TicketStatus.IN_PROGRESS);
    }

    @Test
    void cannotStartFromResolved() {
        assertThatThrownBy(() -> state.start(userWithRole(UserRole.TECHNICIAN)))
                .isInstanceOf(InvalidTicketTransitionException.class);
    }

    @Test
    void cannotResolveAgainFromResolved() {
        assertThatThrownBy(() -> state.resolve(userWithRole(UserRole.TECHNICIAN)))
                .isInstanceOf(InvalidTicketTransitionException.class);
    }
}
