package ru.kirill.notificationservice.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.kirill.notificationservice.dto.NotificationMessage;
import ru.kirill.notificationservice.service.EmailService;


@Component
public class NotificationConsumer {

    private static final Logger log =
            LoggerFactory.getLogger(NotificationConsumer.class);


    private final EmailService emailService;


    public NotificationConsumer(EmailService emailService) {
        this.emailService = emailService;
    }


    @KafkaListener(
            topics = "user-notifications",
            groupId = "notification-group"
    )
    public void consume(NotificationMessage message) {


        log.info(
                "Получено сообщение: {} {}",
                message.getOperation(),
                message.getEmail()
        );


        emailService.sendEmail(message);
    }

}