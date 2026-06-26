package com.schoolManagementSys.enrollmentService.service;

import com.schoolManagementSys.enrollmentService.Dto.ApplicationCreateRequest;
import com.schoolManagementSys.enrollmentService.model.Application;
import com.schoolManagementSys.enrollmentService.model.ApplicationStatus;

public interface ApplicationService {
    Application submitApplication(ApplicationCreateRequest request);

    Application reviewApplication(Long applicationId, ApplicationStatus status);

    Application getApplication(Long applicationId);
}
