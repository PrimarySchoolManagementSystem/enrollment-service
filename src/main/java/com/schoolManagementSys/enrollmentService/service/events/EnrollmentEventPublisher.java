package com.schoolManagementSys.enrollmentService.service.events;

import com.schoolManagementSys.enrollmentService.Dto.events.EnrollmentAcceptedEvent;
import com.schoolManagementSys.enrollmentService.infrastructure.messaging.EnrollmentEventProducer;
import com.schoolManagementSys.enrollmentService.model.Application;
import com.schoolManagementSys.enrollmentService.model.Enrollment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentEventPublisher {
    @Autowired
    private EnrollmentEventProducer producer;

    public void publishEnrollmentAccepted(Enrollment enrollment) {

        Application app = enrollment.getApplication();

        EnrollmentAcceptedEvent event = EnrollmentAcceptedEvent.builder()
                .enrollmentId(enrollment.getId())
                .applicationId(app.getId())
                .learnerName(app.getApplicantNames() + " " + app.getApplicantSurname())
                .grade(enrollment.getGrade().getName())
                .gradeClass(enrollment.getGradeClass().getName())
                .academicYear(enrollment.getAcademicYear())
                .guardianName(app.getGuardianName())
                .guardianEmail(app.getGuardianEmail())
                .guardianPhone(app.getGuardianPhone())
                .build();

        producer.send(event);
    }
}
