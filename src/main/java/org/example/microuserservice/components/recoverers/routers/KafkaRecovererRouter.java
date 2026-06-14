package org.example.microuserservice.components.recoverers.routers;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.example.microuserservice.components.recoverers.eventsRecoverers.EventRecoverer;
import org.springframework.kafka.listener.ConsumerRecordRecoverer;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class KafkaRecovererRouter implements ConsumerRecordRecoverer {

    private final Map<Class<?>, EventRecoverer> recoverers;

    public KafkaRecovererRouter(List<EventRecoverer> recoverers) {
        this.recoverers = recoverers.stream()
                .collect(Collectors.toMap(
                        EventRecoverer::supports,
                        Function.identity()
                ));
    }

    @Override
    public void accept(ConsumerRecord<?, ?> record, Exception ex) {
        Object event = record.value();

        EventRecoverer recoverer = recoverers.get(event.getClass());

        if (recoverer != null) {
            recoverer.recover(event, record, ex);
        } else {
            throw new IllegalStateException(
                    "No recoverer found for event type: "
                            + event.getClass().getName()
            );
        }
    }
}
