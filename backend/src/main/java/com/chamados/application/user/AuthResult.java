package com.chamados.application.user;

import com.chamados.domain.user.User;

public record AuthResult(String token, User user) {
}
