package com.schoolManagementSys.enrollmentService.repository;

import com.schoolManagementSys.enrollmentService.model.Application;
import com.schoolManagementSys.enrollmentService.model.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Year;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByApplicationStatus(ApplicationStatus status);

    List<Application> findByAcademicYear(Year academicYear);

    boolean existsByGuardianNationalIdAndAcademicYear(
            String guardianNationalId,
            Year academicYear
    );
}
