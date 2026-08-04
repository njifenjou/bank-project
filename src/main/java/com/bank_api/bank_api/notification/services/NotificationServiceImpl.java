package com.bank_api.bank_api.notification.services;

import com.bank_api.bank_api.auth_users.entity.User;
import com.bank_api.bank_api.notification.dtos.NotificationDto;
import com.bank_api.bank_api.notification.entity.Notification;
import com.bank_api.bank_api.notification.repo.NotificationRepo;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.nio.charset.StandardCharsets;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepo notificationRepo;
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Override
    @Async
    public void sendNotification(NotificationDto notificationDto, User user) {

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(
                    mimeMessage,
                    MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    StandardCharsets.UTF_8.name()
            );
            mimeMessageHelper.setTo(notificationDto.getRecipient());
            mimeMessageHelper.setSubject(notificationDto.getSubject());

            if(notificationDto.getTemplateName() != null) {
                Context context = new Context();
                context.setVariables(notificationDto.getTemplateVariables());
                String html = templateEngine.process(notificationDto.getTemplateName(), context);
                mimeMessageHelper.setText(html, true);
            }else {
                mimeMessageHelper.setText(notificationDto.getBody(), true);
            }
            mailSender.send(mimeMessage);
            log.info("Notification sent out");

//            Notification notificationToSave = Notification.builder()
//                    .recipient(notificationDto.getRecipient())
//                    .subject(notificationDto.getSubject())
//                    .body(notificationDto.getBody())
//                    .notificationType(notificationDto.getNotificationType())
//                    .user(user)
//                    .build();
//
//            notificationRepo.save(notificationToSave);


        }catch (MessagingException e) {
            log.error(e.getMessage());
        }

    }
}
