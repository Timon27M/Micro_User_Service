package org.example.microuserservice.services;

import lombok.extern.slf4j.Slf4j;
import org.example.microuserservice.events.UserCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {

    @KafkaListener(
            topics = "user-created",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void handleUserCreatedEvent(UserCreatedEvent event, Acknowledgment ack) {
        log.info("=== Received UserCreatedEvent ===");
        log.info("UserID: {}", event.getUserId());
        log.info("Email: {}", event.getEmail());
        log.info("First Name: {}", event.getFirstName());
        log.info("Last Name: {}", event.getLastName());
        log.info("Phone: {}", event.getPhone());
        log.info("================================");

        ack.acknowledge();
    }
}
