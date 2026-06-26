package com.schoolManagementSys.enrollmentService.service.serviceImpl;

import com.schoolManagementSys.enrollmentService.Dto.GradeRequest;
import com.schoolManagementSys.enrollmentService.Dto.GradeResponse;
import com.schoolManagementSys.enrollmentService.exception.DuplicateGradeException;
import com.schoolManagementSys.enrollmentService.exception.GradeNotFoundException;
import com.schoolManagementSys.enrollmentService.model.Grade;
import com.schoolManagementSys.enrollmentService.repository.GradeRepository;
import com.schoolManagementSys.enrollmentService.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class GradeServiceImpl implements GradeService {
    @Autowired
    private GradeRepository gradeRepository;

    @Override
    public GradeResponse createGrade(GradeRequest request) {

            gradeRepository.findByName(request.getName())
                    .ifPresent(grade -> {
                        throw new DuplicateGradeException(
                                "Grade already exists: " + request.getName());
                    });

            Grade grade = new Grade();
            grade.setName(request.getName());
            grade.setGradeCapacity(request.getMaxCapacity());
            //Just to be sure, where is grade MaxCapacity supposed to be set because it not set yet

            Grade savedGrade = gradeRepository.save(grade);

            return mapToResponse(savedGrade);

    }

    @Override
    public List<GradeResponse> createGradeBulk(List<GradeRequest> requests) {

            List<Grade> grades = requests.stream()
                    .map(request -> {

                        gradeRepository.findByName(request.getName())
                                .ifPresent(existing -> {
                                    throw new DuplicateGradeException(
                                            "Grade already exists: "
                                                    + request.getName());
                                });

                        Grade grade = new Grade();
                        grade.setName(request.getName());
                        grade.setGradeCapacity(request.getMaxCapacity());

                        return grade;
                    })
                    .toList();

            return gradeRepository.saveAll(grades)
                    .stream()
                    .map(this::mapToResponse)
                    .toList();

    }

    @Override
    public List<GradeResponse> getAllGrades() {

            return gradeRepository.findAll()
                    .stream()
                    .map(this::mapToResponse)
                    .toList();
    }

    @Override
    public GradeResponse getGradeById(Long id) {


            Grade grade = gradeRepository.findById(id)
                    .orElseThrow(() ->
                            new GradeNotFoundException(
                                    "Grade not found with id: " + id));

            return mapToResponse(grade);
    }

    @Override
    public GradeResponse updateGrade(Long id, GradeRequest request) {

            Grade grade = gradeRepository.findById(id)
                    .orElseThrow(() ->
                            new GradeNotFoundException(
                                    "Grade not found with id: " + id));

            gradeRepository.findByName(request.getName())
                    .filter(existing -> !existing.getId().equals(id))
                    .ifPresent(existing -> {
                        throw new DuplicateGradeException(
                                "Grade already exists: "
                                        + request.getName());
                    });

            grade.setName(request.getName());
            grade.setGradeCapacity(request.getMaxCapacity());

            Grade updatedGrade = gradeRepository.save(grade);

            return mapToResponse(updatedGrade);

    }

    @Override
    public void deleteGrade(Long id) {

            Grade grade = gradeRepository.findById(id)
                    .orElseThrow(() ->
                            new GradeNotFoundException(
                                    "Grade not found with id: " + id));

            gradeRepository.delete(grade);

    }


    private GradeResponse mapToResponse(Grade grade) {

        return GradeResponse.builder()
                .id(grade.getId())
                .name(grade.getName())
                .maxCapacity(grade.getGradeCapacity())
                .build();
    }
}

