package com.bank_api.bank_api.notification.repo;

import com.bank_api.bank_api.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepo extends JpaRepository<Notification, Long  > {


}
