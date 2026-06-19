package org.example.microuserservice.listeners;

import com.finflow.events.EventTopics;
import com.finflow.events.user.create.UserCreatedEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.microuserservice.services.UserService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserEventsListener {
    private final UserService userService;

    @Transactional
    @KafkaListener(
            topics = EventTopics.USER_CREATED,
            groupId = "${spring.kafka.consumer.group-id}",
            concurrency = "6"
    )
    public void userCreatedEventListen(UserCreatedEvent event, Acknowledgment ack) {
        userService.handleUserCreatedEvent(event, ack);
    }
}
