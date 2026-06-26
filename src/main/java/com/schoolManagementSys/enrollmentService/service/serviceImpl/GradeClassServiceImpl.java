package com.schoolManagementSys.enrollmentService.service.serviceImpl;

import com.schoolManagementSys.enrollmentService.Dto.GradeClassRequest;
import com.schoolManagementSys.enrollmentService.Dto.GradeClassResponse;
import com.schoolManagementSys.enrollmentService.exception.DuplicateGradeClassException;
import com.schoolManagementSys.enrollmentService.exception.GradeNotFoundException;
import com.schoolManagementSys.enrollmentService.model.Grade;
import com.schoolManagementSys.enrollmentService.model.GradeClass;
import com.schoolManagementSys.enrollmentService.repository.GradeClassRepository;
import com.schoolManagementSys.enrollmentService.repository.GradeRepository;
import com.schoolManagementSys.enrollmentService.service.GradeClassService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class GradeClassServiceImpl implements GradeClassService {

    @Autowired
    private GradeClassRepository gradeClassRepository;

    @Autowired
    private GradeRepository gradeRepository;

    // 1. CREATE
    @Override
    public GradeClassResponse createGradeClass(GradeClassRequest request) {
        Grade grade = gradeRepository.findById(request.getGradeId())
                .orElseThrow(() ->
                        new GradeNotFoundException("Grade not found: " + request.getGradeId()));
        if (gradeClassRepository.existsByGrade_IdAndName(
                request.getGradeId(), request.getName())) {
            throw new DuplicateGradeClassException(
                    "Class already exists in this grade: " + request.getName());
        }
        GradeClass gradeClass = new GradeClass();
        gradeClass.setName(request.getName());
        gradeClass.setClassCapacity(request.getClassCapacity());
        gradeClass.setGrade(grade);
        GradeClass saved = gradeClassRepository.save(gradeClass);
        return mapToResponse(saved);
    }

    // 2. BULK CREATE
    @Override
    public List<GradeClassResponse> createBulkGradeClass(List<GradeClassRequest> requests) {
        return requests.stream()
                .map(this::createGradeClass)
                .toList();
    }

    // 3. GET BY ID
    @Override
    @Transactional
    public GradeClassResponse getById(Long id) {
        GradeClass gradeClass = gradeClassRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("GradeClass not found: " + id));
        return mapToResponse(gradeClass);
    }

    // 4. GET BY GRADE ID
    @Override
    @Transactional
    public List<GradeClassResponse> getAllClassesByGradeId(Long gradeId) {
        return gradeClassRepository.findByGrade_Id(gradeId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 5. UPDATE
    @Override
    public GradeClassResponse updateGradeClass(Long id, GradeClassRequest request) {
        GradeClass gradeClass = gradeClassRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("GradeClass not found: " + id));
        gradeClass.setName(request.getName());
        gradeClass.setClassCapacity(request.getClassCapacity());
        GradeClass updated = gradeClassRepository.save(gradeClass);
        return mapToResponse(updated);
    }

    // 6. DELETE
    @Override
    public void deleteGradeClass(Long id) {
        if (!gradeClassRepository.existsById(id)) {
            throw new RuntimeException("GradeClass not found: " + id);
        }
        gradeClassRepository.deleteById(id);
    }

    // Mapper
    private GradeClassResponse mapToResponse(GradeClass gradeClass) {
        return GradeClassResponse.builder()
                .id(gradeClass.getId())
                .name(gradeClass.getName())
                .classCapacity(gradeClass.getClassCapacity())
                .gradeName(gradeClass.getGrade().getName())
                .build();
    }
}
