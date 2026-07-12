package com.chamados.infrastructure.persistence.mongo.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Embedded inside TicketDocument - comments live and die with their ticket, so there is no
 * separate Mongo collection or Spring Data repository for them.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommentDocument {

    private String id;
    private String authorId;
    private String authorRole;
    private String text;
    private String type;
    private Instant createdAt;
}
