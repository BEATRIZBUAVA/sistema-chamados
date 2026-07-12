package com.chamados.application.user;

import com.chamados.application.security.PasswordEncoderPort;
import com.chamados.application.security.TokenProvider;
import com.chamados.domain.shared.DomainException;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRepository;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoderPort passwordEncoder;

    @Mock
    private TokenProvider tokenProvider;

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(userRepository, passwordEncoder, tokenProvider);
    }

    @Test
    void registersNewUserAndReturnsToken() {
        when(userRepository.existsByEmail(any())).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("hashed-secret");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(tokenProvider.generateToken(any(), eq(UserRole.CLIENT))).thenReturn("jwt-token");

        AuthResult result = authService.register("Ana", "ana@example.com", "secret123", UserRole.CLIENT);

        assertThat(result.token()).isEqualTo("jwt-token");
        assertThat(result.user().name()).isEqualTo("Ana");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void rejectsRegistrationWithDuplicateEmail() {
        when(userRepository.existsByEmail(any())).thenReturn(true);

        assertThatThrownBy(() -> authService.register("Ana", "ana@example.com", "secret123", UserRole.CLIENT))
                .isInstanceOf(DomainException.class);

        verify(userRepository, never()).save(any());
    }

    @Test
    void loginSucceedsWithMatchingPassword() {
        User existing = User.register("Ana", Email.of("ana@example.com"), Password.fromHash("hashed-secret"), UserRole.CLIENT);
        when(userRepository.findByEmail(any())).thenReturn(Optional.of(existing));
        when(passwordEncoder.matches("secret123", "hashed-secret")).thenReturn(true);
        when(tokenProvider.generateToken(any(), eq(UserRole.CLIENT))).thenReturn("jwt-token");

        AuthResult result = authService.login("ana@example.com", "secret123");

        assertThat(result.token()).isEqualTo("jwt-token");
    }

    @Test
    void loginFailsWithWrongPassword() {
        User existing = User.register("Ana", Email.of("ana@example.com"), Password.fromHash("hashed-secret"), UserRole.CLIENT);
        when(userRepository.findByEmail(any())).thenReturn(Optional.of(existing));
        when(passwordEncoder.matches("wrong", "hashed-secret")).thenReturn(false);

        assertThatThrownBy(() -> authService.login("ana@example.com", "wrong"))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void loginFailsWhenUserDoesNotExist() {
        when(userRepository.findByEmail(any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.login("ghost@example.com", "whatever"))
                .isInstanceOf(DomainException.class);
    }
}
