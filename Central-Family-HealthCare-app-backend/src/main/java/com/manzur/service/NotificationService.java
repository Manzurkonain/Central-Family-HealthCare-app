package com.manzur.service;

import com.manzur.entity.Notification;
import java.util.List;
import java.util.UUID;

public interface NotificationService {
    Notification createNotification(Notification notification);
    List<Notification> getNotifications(UUID userId);
    Notification markAsRead(UUID notificationId);
    void markAllAsRead(UUID userId);
    void deleteNotification(UUID notificationId);
}
