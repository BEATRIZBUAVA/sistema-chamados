package com.chamados.infrastructure.web.mapper;

import com.chamados.domain.user.User;
import com.chamados.infrastructure.web.dto.response.UserResponse;

public final class UserWebMapper {

    private UserWebMapper() {
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(user.id(), user.name(), user.email().value(), user.role());
    }
}
