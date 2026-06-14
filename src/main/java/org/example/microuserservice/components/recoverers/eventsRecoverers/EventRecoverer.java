package org.example.microuserservice.components.recoverers.eventsRecoverers;

import org.apache.kafka.clients.consumer.ConsumerRecord;

public interface EventRecoverer {

    Class<?> supports();

    void recover(Object event, ConsumerRecord<?, ?> record, Exception ex);
}
