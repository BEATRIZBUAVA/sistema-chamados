package com.chamados.domain.user;

import com.chamados.domain.shared.DomainException;

import java.time.Instant;
import java.util.Objects;

/**
 * Aggregate root for an account. Password can only change through {@link #changePassword},
 * never via a direct setter, so every mutation goes through the same validation path.
 */
public class User {

    private final String id;
    private final String name;
    private final Email email;
    private Password password;
    private final UserRole role;
    private final Instant createdAt;

    private User(String id, String name, Email email, Password password, UserRole role, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdAt = createdAt;
    }

    public static User register(String name, Email email, Password password, UserRole role) {
        if (name == null || name.isBlank()) {
            throw new DomainException("Nome do usuario nao pode ser vazio");
        }
        Objects.requireNonNull(email, "email e obrigatorio");
        Objects.requireNonNull(password, "senha e obrigatoria");
        Objects.requireNonNull(role, "papel do usuario e obrigatorio");
        return new User(null, name, email, password, role, Instant.now());
    }

    public static User rehydrate(String id, String name, Email email, Password password, UserRole role, Instant createdAt) {
        return new User(id, name, email, password, role, createdAt);
    }

    public void changePassword(Password newPassword) {
        this.password = Objects.requireNonNull(newPassword, "nova senha e obrigatoria");
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    public Email email() {
        return email;
    }

    public Password password() {
        return password;
    }

    public UserRole role() {
        return role;
    }

    public Instant createdAt() {
        return createdAt;
    }
}
