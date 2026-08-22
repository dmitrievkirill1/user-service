package ru.kirill.notificationservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import ru.kirill.notificationservice.dto.NotificationMessage;



@Service
public class EmailService {

    private static final Logger log =
            LoggerFactory.getLogger(EmailService.class);


    private final JavaMailSender mailSender;


    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }



    public void sendEmail(NotificationMessage message){


        String text;


        if("CREATE".equals(message.getOperation())){

            text = "Здравствуйте! Ваш аккаунт на сайте был успешно создан.";

        }
        else if("DELETE".equals(message.getOperation())){

            text = "Здравствуйте! Ваш аккаунт был удалён.";

        }
        else{

            text = "Неизвестная операция.";

        }



        SimpleMailMessage mail = new SimpleMailMessage();

        mail.setTo(message.getEmail());

        mail.setSubject("Уведомление");

        mail.setText(text);

        log.info(
                "Отправка письма на: {} текст: {}",
                message.getEmail(),
                text
        );

        try {
            mailSender.send(mail);
            log.info("Письмо успешно отправлено");
        } catch (Exception e) {
            log.error("Ошибка отправки письма", e);
        }


    }

}