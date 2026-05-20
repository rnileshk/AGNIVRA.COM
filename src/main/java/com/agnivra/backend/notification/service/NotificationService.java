package com.agnivra.backend.notification.service;

import com.agnivra.backend.enums.NotificationType;
import com.agnivra.backend.exception.ResourceNotFoundException;
import com.agnivra.backend.notification.dto.NotificationResponse;
import com.agnivra.backend.notification.entity.Notification;
import com.agnivra.backend.notification.repository.NotificationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(
            NotificationRepository notificationRepository
    ) {
        this.notificationRepository = notificationRepository;
    }

    public void createNotification(
            String title,
            String message,
            NotificationType type,
            String receiverEmail
    ) {

        Notification notification = new Notification();

        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);
        notification.setReceiverEmail(receiverEmail);

        notificationRepository.save(notification);
    }

    public Page<NotificationResponse> getNotifications(
            String receiverEmail,
            Pageable pageable
    ) {

        return notificationRepository
                .findByReceiverEmailOrderByCreatedAtDesc(
                        receiverEmail,
                        pageable
                )
                .map(this::mapToResponse);
    }

    public long getUnreadCount(String receiverEmail) {
        return notificationRepository
                .countByReceiverEmailAndIsReadFalse(
                        receiverEmail
                );
    }

    public void markAsRead(Long id) {

        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found with id: " + id
                                )
                        );

        notification.setRead(true);

        notificationRepository.save(notification);
    }

    private NotificationResponse mapToResponse(
            Notification notification
    ) {

        return NotificationResponse.builder()
                .id(notification.getId())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .type(notification.getType())
                .receiverEmail(notification.getReceiverEmail())
                .read(notification.isRead())
                .createdAt(notification.getCreatedAt())
                .build();
    }
}