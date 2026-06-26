package com.schoolManagementSys.enrollmentService.Dto.events;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Year;

@Getter
@Setter
@Builder
public class EnrollmentAcceptedEvent {
    private Long enrollmentId;
    private Long applicationId;

    private String learnerName;

    private String grade;
    private String gradeClass;

    private Year academicYear;

    // Guardian snapshot (for notifications)
    private String guardianName;
    private String guardianEmail;
    private String guardianPhone;
}
