package com.schoolManagementSys.enrollmentService.service;

import com.schoolManagementSys.enrollmentService.Dto.GradeRequest;
import com.schoolManagementSys.enrollmentService.Dto.GradeResponse;
import com.schoolManagementSys.enrollmentService.model.Grade;

import java.util.List;
import java.util.Optional;

public interface GradeService {
    GradeResponse createGrade(GradeRequest name);

    List<GradeResponse> createGradeBulk(List<GradeRequest> name);
    GradeResponse getGradeById(Long id);
    List<GradeResponse> getAllGrades();

    GradeResponse updateGrade(Long id, GradeRequest request);

    void deleteGrade(Long id);

}
