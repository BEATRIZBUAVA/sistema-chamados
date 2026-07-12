package com.chamados.domain.notification;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository {

    Notification save(Notification notification);

    Optional<Notification> findById(String id);

    List<Notification> findByRecipientUserId(String recipientUserId);
}
