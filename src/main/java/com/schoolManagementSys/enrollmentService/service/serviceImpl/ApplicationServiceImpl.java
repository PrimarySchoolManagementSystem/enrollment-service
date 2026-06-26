package com.schoolManagementSys.enrollmentService.service.serviceImpl;

import com.schoolManagementSys.enrollmentService.Dto.ApplicationCreateRequest;
import com.schoolManagementSys.enrollmentService.model.Application;
import com.schoolManagementSys.enrollmentService.model.ApplicationStatus;
import com.schoolManagementSys.enrollmentService.model.Grade;
import com.schoolManagementSys.enrollmentService.repository.ApplicationRepository;
import com.schoolManagementSys.enrollmentService.repository.GradeRepository;
import com.schoolManagementSys.enrollmentService.service.ApplicationService;
import com.schoolManagementSys.enrollmentService.service.events.ApplicationEventPublisher;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class ApplicationServiceImpl implements ApplicationService {
    @Autowired
    private ApplicationRepository applicationRepository;
    @Autowired
    private GradeRepository gradeRepository;
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Override
    public Application submitApplication(ApplicationCreateRequest request) {
        Set <Grade> grades = new HashSet<>(gradeRepository.findAllById(request.getGradeIds()));

        Application application = Application.builder()
                .applicantNames(request.getApplicantNames())
                .applicantSurname(request.getApplicantSurname())
                .applicantDOB(request.getApplicantDOB())
                .applicantGender(request.getApplicantGender())
                .grades(grades)
                .academicYear(request.getAcademicYear())
                .term(request.getTerm())
                .previousSchool(request.getPreviousSchool())
                .guardianName(request.getGuardianName())
                .guardianSurname(request.getGuardianSurname())
                .guardianPhone(request.getGuardianPhone())
                .guardianEmail(request.getGuardianEmail())
                .guardianAddress(request.getGuardianAddress())
                .guardianNationalId(request.getGuardianNationalId())
                .applicationStatus(ApplicationStatus.SUBMITTED)
                .submittedAt(LocalDateTime.now())
                .build();

        return applicationRepository.save(application);
    }

    @Override
    public Application reviewApplication(Long applicationId, ApplicationStatus status) {

        Application application = getApplication(applicationId);

        application.setApplicationStatus(status);

        Application saved = applicationRepository.save(application);

        if (status == ApplicationStatus.ACCEPTED) {
            eventPublisher.publishApplicationAccepted(saved);
        }

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Application getApplication(Long applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));
    }
}
