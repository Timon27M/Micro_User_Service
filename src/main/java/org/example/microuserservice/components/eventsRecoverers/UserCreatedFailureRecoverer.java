package org.example.microuserservice.components.eventsRecoverers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.example.microuserservice.eventsDTO.UserCreatedEvent;
import org.example.microuserservice.eventsDTO.UserCreatedFailedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.ConsumerRecordRecoverer;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserCreatedFailureRecoverer implements ConsumerRecordRecoverer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public void accept(
            ConsumerRecord<?, ?> record,
            Exception exception) {

        UserCreatedEvent event =
                (UserCreatedEvent) record.value();

        UserCreatedFailedEvent failedEvent =
                UserCreatedFailedEvent.builder()
                        .sourceService("user-profile-service")
                        .sourceTopic(record.topic())
                        .sourcePartition(record.partition())
                        .sourceOffset(record.offset())
                        .sourceTimestamp(
                                Instant.ofEpochMilli(record.timestamp())
                        )
                        .userId(event.getUserId())
                        .email(event.getEmail())
                        .firstName(event.getFirstName())
                        .lastName(event.getLastName())
                        .phone(event.getPhone())

                        .errorType(exception.getClass().getSimpleName())
                        .errorMessage(exception.getMessage())

                        .build();

        log.error("RECOVERER CALLED OFFSET={}", record.offset());
        kafkaTemplate.send(
                "user-created-failed",
                failedEvent
        );
    }
}
