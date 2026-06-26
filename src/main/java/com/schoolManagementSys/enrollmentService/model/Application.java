package com.schoolManagementSys.enrollmentService.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Applicant (learner) details
    private String applicantNames;
    private String applicantSurname;
    private LocalDate applicantDOB;
    private String applicantGender;

    // Academic info
//    private Long appliedGradeId;        // reference to Grade registry
    @ManyToMany
    @JoinTable(
            name = "application_grades",
            joinColumns = @JoinColumn(name = "application_id"),
            inverseJoinColumns = @JoinColumn(name = "grade_id")
    )
    Set <Grade> grades = new HashSet<>();

    private Year academicYear;

    @Enumerated(EnumType.STRING)
    private Term term;

    private String previousSchool;

    // Application lifecycle
    @Enumerated(EnumType.STRING)
    private ApplicationStatus applicationStatus;

    private LocalDateTime submittedAt;

    // Guardian SNAPSHOT (not identity, not user)
    private String guardianName;
    private String guardianSurname;

    @Pattern(regexp = "^\\+?[0-9]{9,15}$")
    private String guardianPhone;

    @Email
    private String guardianEmail;

    private String guardianAddress;
    @Column(nullable = false)
    private String guardianNationalId;
}
