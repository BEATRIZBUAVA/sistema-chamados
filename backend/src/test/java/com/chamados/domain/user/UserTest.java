package com.chamados.domain.user;

import com.chamados.domain.shared.DomainException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserTest {

    @Test
    void emailIsNormalizedToLowerCase() {
        Email email = Email.of("Someone@Example.COM");
        assertThat(email.value()).isEqualTo("someone@example.com");
    }

    @Test
    void rejectsInvalidEmail() {
        assertThatThrownBy(() -> Email.of("not-an-email")).isInstanceOf(DomainException.class);
    }

    @Test
    void rejectsBlankEmail() {
        assertThatThrownBy(() -> Email.of("  ")).isInstanceOf(DomainException.class);
    }

    @Test
    void registersUserWithValidData() {
        User user = User.register("Ana", Email.of("ana@example.com"), Password.fromHash("hashed"), UserRole.CLIENT);

        assertThat(user.id()).isNull();
        assertThat(user.name()).isEqualTo("Ana");
        assertThat(user.role()).isEqualTo(UserRole.CLIENT);
    }

    @Test
    void rejectsBlankName() {
        assertThatThrownBy(() -> User.register(" ", Email.of("ana@example.com"), Password.fromHash("hashed"), UserRole.CLIENT))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void changePasswordReplacesHash() {
        User user = User.register("Ana", Email.of("ana@example.com"), Password.fromHash("old-hash"), UserRole.CLIENT);
        user.changePassword(Password.fromHash("new-hash"));
        assertThat(user.password().hash()).isEqualTo("new-hash");
    }
}
