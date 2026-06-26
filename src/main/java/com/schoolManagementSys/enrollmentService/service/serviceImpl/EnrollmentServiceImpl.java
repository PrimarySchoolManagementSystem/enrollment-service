package com.schoolManagementSys.enrollmentService.service.serviceImpl;

import com.schoolManagementSys.enrollmentService.Dto.EnrollmentRequest;
import com.schoolManagementSys.enrollmentService.model.*;
import com.schoolManagementSys.enrollmentService.repository.ApplicationRepository;
import com.schoolManagementSys.enrollmentService.repository.EnrollmentRepository;
import com.schoolManagementSys.enrollmentService.repository.GradeClassRepository;
import com.schoolManagementSys.enrollmentService.repository.GradeRepository;
import com.schoolManagementSys.enrollmentService.service.EnrollmentService;
import com.schoolManagementSys.enrollmentService.service.events.EnrollmentEventPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private ApplicationRepository applicationRepository;
    @Autowired
    private GradeRepository gradeRepository;
    @Autowired
    private GradeClassRepository gradeClassRepository;
    @Autowired
    private EnrollmentEventPublisher eventPublisher;

    @Override
    public Enrollment enroll(EnrollmentRequest request) {

        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new IllegalStateException("Application not found"));

        if (application.getApplicationStatus() != ApplicationStatus.ACCEPTED) {
            throw new IllegalStateException("Application must be ACCEPTED before enrollment");
        }

        Grade grade = gradeRepository.findById(request.getGradeId())
                .orElseThrow(() -> new IllegalArgumentException("Grade not found"));

        GradeClass gradeClass = gradeClassRepository.findById(request.getGradeClassId())
                .orElseThrow(() -> new IllegalArgumentException("Grade class not found"));

        Enrollment enrollment = Enrollment.builder()
                .application(application)
                .grade(grade)
                .gradeClass(gradeClass)
                .academicYear(request.getAcademicYear())
                .enrollmentDate(LocalDate.now())
                .enrollmentStatus(EnrollmentStatus.CONFIRMED)
                .build();

        Enrollment saved = enrollmentRepository.save(enrollment);

        eventPublisher.publishEnrollmentAccepted(saved);

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Enrollment getEnrollment(Long enrollmentId) {
        return enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new IllegalArgumentException("Enrollment not found"));
    }

    @Override
    public List<Long> getPersonIdsByGrade(Long gradeId) {

        List<Enrollment> enrollments =
                enrollmentRepository.findByGrade_Id(gradeId);

        return enrollments.stream()
                .map(Enrollment::getPersonId)
                .toList();
    }

    @Override
    public List<Long> getAllPersonsByGrade(String gradeName) {

        List<Enrollment> enrollments =
                enrollmentRepository.findByGrade_Name(gradeName);

        return enrollments.stream()
                .map(Enrollment::getPersonId)
                .toList();
    }
}
