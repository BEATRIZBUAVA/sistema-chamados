package com.chamados.infrastructure.web.controller;

import com.chamados.application.notification.NotificationService;
import com.chamados.infrastructure.web.dto.response.NotificationResponse;
import com.chamados.infrastructure.web.mapper.NotificationWebMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> list(Authentication authentication) {
        var notifications = notificationService.listForUser(authentication.getName());
        return ResponseEntity.ok(notifications.stream().map(NotificationWebMapper::toResponse).collect(Collectors.toList()));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(@PathVariable String id, Authentication authentication) {
        var notification = notificationService.markAsRead(id, authentication.getName());
        return ResponseEntity.ok(NotificationWebMapper.toResponse(notification));
    }
}
