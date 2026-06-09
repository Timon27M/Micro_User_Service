package org.example.microuserservice.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.microuserservice.entities.UserProfile;
import org.example.microuserservice.events.UserCreatedEvent;
import org.example.microuserservice.repositories.UserProfileRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserProfileRepository userProfileRepository;

//    @Transactional
    @KafkaListener(
            topics = "user-created",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void handleUserCreatedEvent(UserCreatedEvent event, Acknowledgment ack) {
        throw new RuntimeException("boom");
//        log.info("СОБЫТИЕ ПРИШЛО");
//
//        UserProfile user = new UserProfile(event.getUserId(), event.getEmail(), event.getFirstName(), event.getLastName(), event.getPhone());
//
////        throw new RuntimeException("Ошибка");
//        userProfileRepository.save(user);
//        ack.acknowledge();
//        log.info("UserID: {}", event.getUserId());
//        log.info("УСПЕШНО СОЗДАН!");
    }
}
