package ru.kirill.notificationservice.controller;


import org.springframework.web.bind.annotation.*;
import ru.kirill.notificationservice.dto.NotificationMessage;
import ru.kirill.notificationservice.service.EmailService;


@RestController
@RequestMapping("/notifications")
public class NotificationController {


    private final EmailService emailService;


    public NotificationController(EmailService emailService) {
        this.emailService = emailService;
    }



    @PostMapping
    public String send(@RequestBody NotificationMessage message){

        emailService.sendEmail(message);

        return "Email sent";

    }

}