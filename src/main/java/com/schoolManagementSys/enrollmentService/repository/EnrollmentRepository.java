package com.schoolManagementSys.enrollmentService.repository;

import com.schoolManagementSys.enrollmentService.model.Enrollment;
import com.schoolManagementSys.enrollmentService.model.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Year;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByApplicationId(Long applicationId);

    List<Enrollment> findByAcademicYear(Year academicYear);

    List<Enrollment> findByEnrollmentStatus(EnrollmentStatus status);

    List<Enrollment> findByGrade_Id(Long gradeId);

    List<Enrollment> findByGrade_Name(String gradeName);
}
