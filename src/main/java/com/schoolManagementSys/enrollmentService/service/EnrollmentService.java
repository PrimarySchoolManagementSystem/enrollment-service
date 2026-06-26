package com.schoolManagementSys.enrollmentService.service;

import com.schoolManagementSys.enrollmentService.Dto.EnrollmentRequest;
import com.schoolManagementSys.enrollmentService.model.Enrollment;

import java.util.List;

public interface EnrollmentService {
    Enrollment enroll(EnrollmentRequest request);

    Enrollment getEnrollment(Long enrollmentId);

    List<Long> getAllPersonsByGrade(String gradeName);
    List<Long> getPersonIdsByGrade(Long gradeId);
}
