package com.schoolManagementSys.enrollmentService.Dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Year;

@Getter
@Setter
public class EnrollmentRequest {
    private Long applicationId;

    private Long gradeId;

    private Long gradeClassId;

    private Year academicYear;
//    Why don't we have term in here

}
