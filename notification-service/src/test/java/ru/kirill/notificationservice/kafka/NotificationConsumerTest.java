package ru.kirill.notificationservice.kafka;


import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.kirill.notificationservice.dto.NotificationMessage;
import ru.kirill.notificationservice.service.EmailService;


class NotificationConsumerTest {


    @Test
    void shouldSendEmailAfterKafkaMessage(){


        EmailService emailService =
                Mockito.mock(EmailService.class);



        NotificationConsumer consumer =
                new NotificationConsumer(emailService);



        NotificationMessage message =
                new NotificationMessage(
                        "CREATE",
                        "test@mail.com"
                );



        consumer.consume(message);



        Mockito.verify(emailService)
                .sendEmail(message);


    }

}