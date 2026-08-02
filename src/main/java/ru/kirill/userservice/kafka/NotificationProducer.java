package ru.kirill.userservice.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import ru.kirill.userservice.dto.NotificationMessage;

@Component
public class NotificationProducer {

    private final KafkaTemplate<String, NotificationMessage> kafkaTemplate;

    private static final String TOPIC = "user-notifications";


    public NotificationProducer(KafkaTemplate<String, NotificationMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void sendNotification(NotificationMessage message) {
        kafkaTemplate.send(TOPIC, message.getEmail(), message);
    }
}