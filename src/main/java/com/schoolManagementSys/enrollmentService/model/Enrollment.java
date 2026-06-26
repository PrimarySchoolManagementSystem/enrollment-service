package com.schoolManagementSys.enrollmentService.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.Year;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Enrollment is ALWAYS based on an accepted application
    @OneToOne(optional = false)
    private Application application;

    private Long personId;

    // Internal academic structure (same service → relations)
    @ManyToOne(optional = false)
    private Grade grade;

    @ManyToOne(optional = false)
    private GradeClass gradeClass;

    private Year academicYear;

    private LocalDate enrollmentDate;

    @Enumerated(EnumType.STRING)
    private EnrollmentStatus enrollmentStatus;
}
