package com.bank_api.bank_api.notification.services;

import com.bank_api.bank_api.auth_users.entity.User;
import com.bank_api.bank_api.notification.dtos.NotificationDto;

public interface NotificationService {
    void sendNotification(NotificationDto notificationDto, User user);
}
