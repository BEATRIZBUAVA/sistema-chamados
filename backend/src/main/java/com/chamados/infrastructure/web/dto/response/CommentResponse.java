package com.chamados.infrastructure.web.dto.response;

import com.chamados.domain.comment.CommentType;
import com.chamados.domain.user.UserRole;

import java.time.Instant;

public record CommentResponse(
        String id,
        String authorId,
        UserRole authorRole,
        String text,
        CommentType type,
        Instant createdAt
) {
}
