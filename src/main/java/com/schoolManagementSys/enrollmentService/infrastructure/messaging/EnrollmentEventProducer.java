package com.schoolManagementSys.enrollmentService.infrastructure.messaging;

import com.schoolManagementSys.enrollmentService.Dto.events.EnrollmentAcceptedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentEventProducer {
    @Autowired
    private KafkaTemplate<String, EnrollmentAcceptedEvent> kafkaTemplate;

    public void send(EnrollmentAcceptedEvent event) {
        kafkaTemplate.send("enrollment.accepted", event.getEnrollmentId().toString(), event);
    }

}
