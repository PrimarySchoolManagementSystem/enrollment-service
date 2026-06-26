package com.schoolManagementSys.enrollmentService.Dto.events;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Year;

@Getter
@Setter
@Builder
public class ApplicationAcceptedEvent {
    private Long applicationId;
    private Year academicYear;

    // learner
    private String applicantNames;
    private String applicantSurname;
    private LocalDate applicantDOB;

    // guardian snapshot
    private String guardianName;
    private String guardianSurname;
    private String guardianEmail;
    private String guardianPhone;
}
