package org.example.microuserservice.components.recoverers.eventsRecoverers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.example.microuserservice.config.kafka.KafkaTopicsProperties;
import org.example.microuserservice.eventsDTO.UserCreatedEvent;
import org.example.microuserservice.eventsDTO.UserCreatedFailedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserCreatedRecoverer implements EventRecoverer {
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final KafkaTopicsProperties topics;

    @Override
    public Class<?> supports() {
        return UserCreatedEvent.class;
    }

    @Override
    public void recover(Object event, ConsumerRecord<?, ?> record, Exception ex) {

        if (!(event instanceof UserCreatedEvent userEvent)) {
            throw new IllegalArgumentException(
                    "Expected UserCreatedEvent but got " +
                            event.getClass().getName()
            );
        }

        UserCreatedFailedEvent failedEvent =
                UserCreatedFailedEvent.builder()
                        .sourceService("user-profile-service")
                        .sourceTopic(record.topic())
                        .sourcePartition(record.partition())
                        .sourceOffset(record.offset())
                        .sourceTimestamp(
                                Instant.ofEpochMilli(record.timestamp())
                        )
                        .userId(userEvent.getUserId())
                        .email(userEvent.getEmail())
                        .firstName(userEvent.getFirstName())
                        .lastName(userEvent.getLastName())
                        .phone(userEvent.getPhone())

                        .errorType(ex.getClass().getSimpleName())
                        .errorMessage(ex.getMessage())

                        .build();

        log.error("RECOVERER CALLED OFFSET={}", record.offset());
        kafkaTemplate.send(
                topics.userCreatedFailed(),
                failedEvent
        );
    }
}
