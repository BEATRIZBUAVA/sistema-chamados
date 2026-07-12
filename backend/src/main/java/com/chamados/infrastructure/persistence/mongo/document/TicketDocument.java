package com.chamados.infrastructure.persistence.mongo.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "tickets")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TicketDocument {

    @Id
    private String id;

    private String title;
    private String description;

    @Indexed
    private String status;

    private String priority;
    private String category;

    @Indexed
    private String requesterId;

    @Indexed
    private String assigneeId;

    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant dueDate;

    private List<CommentDocument> comments = new ArrayList<>();
}
