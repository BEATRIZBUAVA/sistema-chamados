package com.chamados.application.notification;

import com.chamados.domain.notification.Notification;
import com.chamados.domain.notification.NotificationRepository;
import com.chamados.domain.shared.DomainException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> listForUser(String userId) {
        return notificationRepository.findByRecipientUserId(userId);
    }

    public Notification markAsRead(String notificationId, String requestingUserId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new DomainException("Notificacao nao encontrada: " + notificationId));
        if (!notification.recipientUserId().equals(requestingUserId)) {
            throw new DomainException("Notificacao nao pertence ao usuario autenticado");
        }
        notification.markAsRead();
        return notificationRepository.save(notification);
    }
}
