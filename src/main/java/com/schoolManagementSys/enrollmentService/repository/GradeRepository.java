package com.schoolManagementSys.enrollmentService.repository;

import com.schoolManagementSys.enrollmentService.model.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GradeRepository extends JpaRepository<Grade, Long> {
    Optional<Grade> findByName(String name);


}
