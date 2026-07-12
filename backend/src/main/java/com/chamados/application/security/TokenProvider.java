package com.chamados.application.security;

import com.chamados.domain.user.UserRole;

/**
 * Abstracts JWT (or any other token scheme) away from AuthService.
 */
public interface TokenProvider {

    String generateToken(String userId, UserRole role);

    Claims parse(String token);

    record Claims(String userId, UserRole role) {
    }
}
