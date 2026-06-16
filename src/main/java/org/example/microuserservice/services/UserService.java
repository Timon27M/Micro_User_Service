package org.example.microuserservice.services;

import com.finflow.events.user.create.UserCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.microuserservice.entities.UserProfile;
import org.example.microuserservice.repositories.UserProfileRepository;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserProfileRepository userProfileRepository;

    public void handleUserCreatedEvent(UserCreatedEvent event, Acknowledgment ack) {
        log.info("СОБЫТИЕ ПРИШЛО");

        UserProfile user = new UserProfile(event.getUserId(), event.getEmail(), event.getFirstName(), event.getLastName(), event.getPhone());

        userProfileRepository.saveAndFlush(user);
        ack.acknowledge();
        log.info("UserID: {}", event.getUserId());
        log.info("УСПЕШНО СОЗДАН!");
    }
}
