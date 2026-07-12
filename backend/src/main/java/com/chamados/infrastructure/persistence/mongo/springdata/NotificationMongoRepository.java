package com.chamados.infrastructure.persistence.mongo.springdata;

import com.chamados.infrastructure.persistence.mongo.document.NotificationDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface NotificationMongoRepository extends MongoRepository<NotificationDocument, String> {

    List<NotificationDocument> findByRecipientUserIdOrderByCreatedAtDesc(String recipientUserId);
}
