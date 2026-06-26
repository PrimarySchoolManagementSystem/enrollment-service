package com.schoolManagementSys.enrollmentService.infrastructure.messaging;

import com.schoolManagementSys.enrollmentService.Dto.events.ApplicationAcceptedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class ApplicationEventProducer {
    @Autowired
    private KafkaTemplate<String, ApplicationAcceptedEvent> kafkaTemplate;

    private static final String TOPIC = "application.accepted";

    public void send(ApplicationAcceptedEvent event) {
        kafkaTemplate.send(
                TOPIC,
                event.getApplicationId().toString(),
                event
        );
    }
}
