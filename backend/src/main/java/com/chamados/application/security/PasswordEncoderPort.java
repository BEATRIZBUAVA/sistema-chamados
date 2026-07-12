package com.chamados.application.security;

/**
 * Abstracts the hashing algorithm (BCrypt today) away from AuthService, so User/Password
 * never need to know how a hash is produced or verified.
 */
public interface PasswordEncoderPort {

    String encode(String rawPassword);

    boolean matches(String rawPassword, String hash);
}
