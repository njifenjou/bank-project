package com.bank_api.bank_api;

import com.bank_api.bank_api.auth_users.entity.User;
import com.bank_api.bank_api.enums.NotificationType;
import com.bank_api.bank_api.notification.dtos.NotificationDto;
import com.bank_api.bank_api.notification.entity.Notification;
import com.bank_api.bank_api.notification.services.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@RequiredArgsConstructor
public class BankApiApplication {

	private final NotificationService notificationService;

	public static void main(String[] args) {
		SpringApplication.run(BankApiApplication.class, args);

	}

	@Bean
	CommandLineRunner runner() {
		return args -> {
			NotificationDto notificationDto = NotificationDto.builder()
					.recipient("njifenjou221@gmail.com")
					.subject(("Hello Testing email"))
					.body("This is our first Testing email")
					.notificationType(NotificationType.EMAIL)
					.build();
			notificationService.sendNotification(notificationDto, new User());
		};

	}

}
