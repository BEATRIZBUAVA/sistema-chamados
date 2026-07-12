package com.chamados.domain.comment;

import com.chamados.domain.shared.DomainException;
import com.chamados.domain.user.UserRole;

import java.time.Instant;

/**
 * A single entry in a Ticket's timeline. USER_MESSAGE and SYSTEM_EVENT share this type
 * instead of living in two parallel collections, so the timeline and the audit history are
 * always the exact same list, in the exact same order.
 */
public final class Comment {

    private final String id;
    private final String authorId;
    private final UserRole authorRole;
    private final String text;
    private final CommentType type;
    private final Instant createdAt;

    private Comment(String id, String authorId, UserRole authorRole, String text, CommentType type, Instant createdAt) {
        this.id = id;
        this.authorId = authorId;
        this.authorRole = authorRole;
        this.text = text;
        this.type = type;
        this.createdAt = createdAt;
    }

    public static Comment userMessage(String authorId, UserRole authorRole, String text) {
        if (text == null || text.isBlank()) {
            throw new DomainException("Comentario nao pode ser vazio");
        }
        return new Comment(null, authorId, authorRole, text, CommentType.USER_MESSAGE, Instant.now());
    }

    public static Comment systemEvent(String text) {
        return new Comment(null, null, null, text, CommentType.SYSTEM_EVENT, Instant.now());
    }

    public static Comment rehydrate(String id, String authorId, UserRole authorRole, String text,
                                     CommentType type, Instant createdAt) {
        return new Comment(id, authorId, authorRole, text, type, createdAt);
    }

    public String id() {
        return id;
    }

    public String authorId() {
        return authorId;
    }

    public UserRole authorRole() {
        return authorRole;
    }

    public String text() {
        return text;
    }

    public CommentType type() {
        return type;
    }

    public Instant createdAt() {
        return createdAt;
    }
}
