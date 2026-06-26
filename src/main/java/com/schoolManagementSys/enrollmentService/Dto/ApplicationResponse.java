package com.schoolManagementSys.enrollmentService.Dto;

import com.schoolManagementSys.enrollmentService.model.ApplicationStatus;
import com.schoolManagementSys.enrollmentService.model.Term;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;

@Getter
@Builder
public class ApplicationResponse {
    private Long id;
    private String applicantNames;
    private String applicantSurname;

    private ApplicationStatus status;
    private Year academicYear;
    private Term term;

    private List<String> appliedGrades;

    private LocalDateTime submittedAt;
}
