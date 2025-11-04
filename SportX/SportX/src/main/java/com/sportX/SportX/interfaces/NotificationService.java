package com.sportX.SportX.interfaces;

// NotificationService.java

import com.sportX.SportX.entities.Notification;
import java.util.List;

public interface NotificationService {
    Notification sendNotification(Notification notification);
    List<Notification> getNotificationsByMemberId(Long memberId);
    List<Notification> getAllNotifications();
    Notification updateNotification(Long id, Notification notificationDetails);
    void deleteNotification(Long id);
    List<Notification> getNotificationsByStatus(String status);
}