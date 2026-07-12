package com.chamados.infrastructure.persistence.mongo.adapter;

import com.chamados.domain.notification.Notification;
import com.chamados.domain.notification.NotificationRepository;
import com.chamados.infrastructure.persistence.mongo.document.NotificationDocument;
import com.chamados.infrastructure.persistence.mongo.mapper.NotificationDocumentMapper;
import com.chamados.infrastructure.persistence.mongo.springdata.NotificationMongoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class NotificationRepositoryMongoAdapter implements NotificationRepository {

    private final NotificationMongoRepository mongoRepository;

    public NotificationRepositoryMongoAdapter(NotificationMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Notification save(Notification notification) {
        NotificationDocument saved = mongoRepository.save(NotificationDocumentMapper.toDocument(notification));
        return NotificationDocumentMapper.toDomain(saved);
    }

    @Override
    public Optional<Notification> findById(String id) {
        return mongoRepository.findById(id).map(NotificationDocumentMapper::toDomain);
    }

    @Override
    public List<Notification> findByRecipientUserId(String recipientUserId) {
        return mongoRepository.findByRecipientUserIdOrderByCreatedAtDesc(recipientUserId).stream()
                .map(NotificationDocumentMapper::toDomain).collect(Collectors.toList());
    }
}
