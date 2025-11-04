package com.sportX.SportX.repositories;

// NotificationRepository.java

import com.sportX.SportX.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientId(Long memberId);
    List<Notification> findByStatus(String status);
    List<Notification> findByNotificationType(String notificationType);
}
