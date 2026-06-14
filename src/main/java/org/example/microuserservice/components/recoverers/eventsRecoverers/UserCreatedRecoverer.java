package org.example.microuserservice.components.recoverers.eventsRecoverers;

import com.finflow.events.user.UserCreatedEvent;
import com.finflow.events.userrecoverer.UserCreatedFailedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.example.microuserservice.config.kafka.KafkaTopicsProperties;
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
                new UserCreatedFailedEvent(
                        "user-profile-service",
                        record.topic(),
                        record.partition(),
                        record.offset(),
                        Instant.ofEpochMilli(record.timestamp()),
                        userEvent.getUserId(),
                        userEvent.getEmail(),
                        userEvent.getFirstName(),
                        userEvent.getLastName(),
                        userEvent.getPhone(),
                        ex.getClass().getSimpleName(),
                        ex.getMessage(),
                        null,
                        null,
                        null
                );

        log.error("RECOVERER CALLED OFFSET={}", record.offset());
        kafkaTemplate.send(
                topics.userCreatedFailed(),
                failedEvent
        );
    }
}
