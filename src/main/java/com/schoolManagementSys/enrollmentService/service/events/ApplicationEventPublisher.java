package com.schoolManagementSys.enrollmentService.service.events;

import com.schoolManagementSys.enrollmentService.Dto.events.ApplicationAcceptedEvent;
import com.schoolManagementSys.enrollmentService.infrastructure.messaging.ApplicationEventProducer;
import com.schoolManagementSys.enrollmentService.model.Application;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ApplicationEventPublisher {
    @Autowired
    private ApplicationEventProducer producer;

    public void publishApplicationAccepted(Application application) {

        ApplicationAcceptedEvent event = ApplicationAcceptedEvent.builder()
                .applicationId(application.getId())
                .academicYear(application.getAcademicYear())
                .applicantNames(application.getApplicantNames())
                .applicantSurname(application.getApplicantSurname())
                .applicantDOB(application.getApplicantDOB())
                .guardianName(application.getGuardianName())
                .guardianSurname(application.getGuardianSurname())
                .guardianEmail(application.getGuardianEmail())
                .guardianPhone(application.getGuardianPhone())
                .build();

        producer.send(event);
    }
}
