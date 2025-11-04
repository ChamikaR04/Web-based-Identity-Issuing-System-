package com.sportX.SportX.services;

// NotificationServiceImpl.java

import com.sportX.SportX.entities.Notification;
import com.sportX.SportX.interfaces.NotificationService;
import com.sportX.SportX.repositories.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    public Notification sendNotification(Notification notification) {
        notification.setSentDate(LocalDateTime.now());
        notification.setStatus("SENT");

        // In a real application, you would integrate with email/SMS services here

        return notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getNotificationsByMemberId(Long memberId) {
        return notificationRepository.findByRecipientId(memberId);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    @Override
    public Notification updateNotification(Long id, Notification notificationDetails) {
        return notificationRepository.findById(id)
                .map(notification -> {
                    notification.setTitle(notificationDetails.getTitle());
                    notification.setMessage(notificationDetails.getMessage());
                    notification.setNotificationType(notificationDetails.getNotificationType());
                    notification.setStatus(notificationDetails.getStatus());
                    return notificationRepository.save(notification);
                })
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
    }

    @Override
    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }

    @Override
    public List<Notification> getNotificationsByStatus(String status) {
        return notificationRepository.findByStatus(status);
    }
}
