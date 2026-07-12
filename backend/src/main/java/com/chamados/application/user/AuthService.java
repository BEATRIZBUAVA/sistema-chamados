package com.chamados.application.user;

import com.chamados.application.security.PasswordEncoderPort;
import com.chamados.application.security.TokenProvider;
import com.chamados.domain.shared.DomainException;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRepository;
import com.chamados.domain.user.UserRole;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoderPort passwordEncoder;
    private final TokenProvider tokenProvider;

    public AuthService(UserRepository userRepository, PasswordEncoderPort passwordEncoder, TokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenProvider = tokenProvider;
    }

    public AuthResult register(String name, String rawEmail, String rawPassword, UserRole role) {
        Email email = Email.of(rawEmail);
        if (userRepository.existsByEmail(email)) {
            throw new DomainException("Ja existe um usuario cadastrado com este email");
        }
        Password password = Password.fromHash(passwordEncoder.encode(rawPassword));
        User user = userRepository.save(User.register(name, email, password, role));
        String token = tokenProvider.generateToken(user.id(), user.role());
        return new AuthResult(token, user);
    }

    public AuthResult login(String rawEmail, String rawPassword) {
        Email email = Email.of(rawEmail);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new DomainException("Credenciais invalidas"));
        if (!passwordEncoder.matches(rawPassword, user.password().hash())) {
            throw new DomainException("Credenciais invalidas");
        }
        String token = tokenProvider.generateToken(user.id(), user.role());
        return new AuthResult(token, user);
    }
}
