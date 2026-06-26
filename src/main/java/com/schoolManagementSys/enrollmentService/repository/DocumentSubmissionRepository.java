package com.schoolManagementSys.enrollmentService.repository;

import com.schoolManagementSys.enrollmentService.model.DocumentStatus;
import com.schoolManagementSys.enrollmentService.model.DocumentSubmission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentSubmissionRepository extends JpaRepository<DocumentSubmission, Long> {
    List<DocumentSubmission> findByApplicationId(Long applicationId);

    List<DocumentSubmission> findByStatus(DocumentStatus status);
}
