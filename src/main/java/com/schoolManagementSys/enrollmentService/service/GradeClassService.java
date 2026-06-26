package com.schoolManagementSys.enrollmentService.service;

import com.schoolManagementSys.enrollmentService.Dto.GradeClassRequest;
import com.schoolManagementSys.enrollmentService.Dto.GradeClassResponse;
import com.schoolManagementSys.enrollmentService.Dto.GradeRequest;

import java.util.List;

public interface GradeClassService {
    GradeClassResponse createGradeClass(GradeClassRequest request);

    List<GradeClassResponse> createBulkGradeClass(List<GradeClassRequest> requests);

    GradeClassResponse getById(Long id);

//    List<GradeClassResponse> getAllClassesByGrade(GradeRequest name);
    List<GradeClassResponse> getAllClassesByGradeId(Long id);

    GradeClassResponse updateGradeClass(Long id, GradeClassRequest request);

    void deleteGradeClass(Long id);
}
