package com.schoolManagementSys.enrollmentService.service;

import com.schoolManagementSys.enrollmentService.Dto.DocumentUploadRequest;
import com.schoolManagementSys.enrollmentService.model.DocumentStatus;
import com.schoolManagementSys.enrollmentService.model.DocumentSubmission;

public interface DocumentSubmissionService {
    DocumentSubmission upload(DocumentUploadRequest request);

    void verify(Long documentId, DocumentStatus status);
}
