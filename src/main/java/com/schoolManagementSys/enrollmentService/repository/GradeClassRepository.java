package com.schoolManagementSys.enrollmentService.repository;

import com.schoolManagementSys.enrollmentService.model.GradeClass;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GradeClassRepository extends JpaRepository<GradeClass, Long> {
//    List<GradeClass> findByGradeId(Long gradeId);
    List<GradeClass> findByGrade_Id(Long gradeId);

    boolean existsByGrade_IdAndName(Long gradeId, String name);

}
