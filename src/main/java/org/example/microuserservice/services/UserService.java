package org.example.microuserservice.services;

import com.finflow.events.user.create.UserCreatedEvent;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.microuserservice.dto.personalInfoDTO.PersonalInfoRequest;
import org.example.microuserservice.entities.UserProfile;
import org.example.microuserservice.exceptions.AccountAlreadyConfirmedException;
import org.example.microuserservice.grpc.clients.AccountGrpcClient;
import org.example.microuserservice.repositories.UserProfileRepository;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
    private final UserProfileRepository userProfileRepository;
    private final AccountGrpcClient accountGrpcClient;

    public void handleUserCreatedEvent(UserCreatedEvent event, Acknowledgment ack) {
        log.info("СОБЫТИЕ ПРИШЛО");

        UserProfile user = new UserProfile(event.getUserId(), event.getEmail(), event.getFirstName(), event.getLastName(), event.getPhone());

        userProfileRepository.saveAndFlush(user);
        ack.acknowledge();
        log.info("UserID: {}", event.getUserId());
        log.info("УСПЕШНО СОЗДАН!");
    }

    @Transactional
    public void acceptUserProfile(PersonalInfoRequest request, UUID userId) {
        UserProfile userProfile = userProfileRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User profile not found with id: " + userId
                ));

        if (userProfile.isAccepted()) {
            throw new AccountAlreadyConfirmedException(userProfile.getEmail());
        }

        userProfile.setCitizenship(request.citizenship());
        userProfile.setDateOfBirth(request.dateOfBirth());
        userProfile.setCountry(request.country());
        userProfile.setAcceptStatus(UserProfile.AcceptStatus.ACCEPT);

        userProfileRepository.saveAndFlush(userProfile);

        accountGrpcClient.createAccount(userId);
    }

}
