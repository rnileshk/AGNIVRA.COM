package com.agnivra.backend.notification.repository;

import com.agnivra.backend.notification.entity.Notification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    Page<Notification> findByReceiverEmailOrderByCreatedAtDesc(
            String receiverEmail,
            Pageable pageable
    );

    long countByReceiverEmailAndIsReadFalse(
            String receiverEmail
    );
}