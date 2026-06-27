package com.poc.notificationmod;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = "spring.kafka.bootstrap-servers=localhost:39092")
class NotificationModApplicationTests {

    @Test
    void contextLoads() {
    }
}
