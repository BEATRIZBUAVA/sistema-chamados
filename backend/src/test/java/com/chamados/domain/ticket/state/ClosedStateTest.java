package com.chamados.domain.ticket.state;

import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ClosedStateTest {

    private final ClosedState state = ClosedState.INSTANCE;

    private User admin() {
        return User.register("Admin", Email.of("admin@example.com"), Password.fromHash("hash"), UserRole.ADMIN);
    }

    @Test
    void statusIsClosed() {
        assertThat(state.status()).isEqualTo(TicketStatus.CLOSED);
    }

    @Test
    void isTerminalNoTransitionsAllowed() {
        assertThatThrownBy(() -> state.start(admin())).isInstanceOf(InvalidTicketTransitionException.class);
        assertThatThrownBy(() -> state.resolve(admin())).isInstanceOf(InvalidTicketTransitionException.class);
        assertThatThrownBy(() -> state.reopen(admin())).isInstanceOf(InvalidTicketTransitionException.class);
        assertThatThrownBy(() -> state.close(admin())).isInstanceOf(InvalidTicketTransitionException.class);
    }
}
