package com.schoolManagementSys.enrollmentService.Dto;

import com.schoolManagementSys.enrollmentService.model.EnrollmentStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Year;

@Getter
@Builder
public class EnrollmentResponse {
    private Long enrollmentId;
    private Long applicationId;

    private String grade;
    private String gradeClass;

    private Year academicYear;
    private EnrollmentStatus status;
}
