package com.schoolManagementSys.enrollmentService.Dto;

import com.schoolManagementSys.enrollmentService.model.Term;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;

@Getter
@Setter
public class ApplicationCreateRequest {
    // Applicant
    private String applicantNames;
    private String applicantSurname;
    private LocalDate applicantDOB;
    private String applicantGender;

    // Grade preferences (IDs only)
    private List<Long> gradeIds;

    private Year academicYear;
    private Term term;
    private String previousSchool;

    // Guardian snapshot
    private String guardianName;
    private String guardianSurname;
    private String guardianPhone;
    private String guardianEmail;
    private String guardianAddress;
    private String guardianNationalId;
}
