package ru.kirill.notificationservice;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest(
        properties = {
                "spring.mail.host=localhost",
                "spring.mail.port=3025",
                "spring.mail.username=test",
                "spring.mail.password=test"
        }
)
class NotificationServiceApplicationTests {


    @Test
    void contextLoads() {

    }

}