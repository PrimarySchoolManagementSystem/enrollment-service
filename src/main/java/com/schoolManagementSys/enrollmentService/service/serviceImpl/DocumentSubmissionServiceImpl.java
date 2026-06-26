package com.schoolManagementSys.enrollmentService.service.serviceImpl;

import com.schoolManagementSys.enrollmentService.Dto.DocumentUploadRequest;
import com.schoolManagementSys.enrollmentService.model.Application;
import com.schoolManagementSys.enrollmentService.model.DocumentStatus;
import com.schoolManagementSys.enrollmentService.model.DocumentSubmission;
import com.schoolManagementSys.enrollmentService.repository.ApplicationRepository;
import com.schoolManagementSys.enrollmentService.repository.DocumentSubmissionRepository;
import com.schoolManagementSys.enrollmentService.service.DocumentSubmissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DocumentSubmissionServiceImpl implements DocumentSubmissionService {
    private DocumentSubmissionRepository documentRepository;
    private ApplicationRepository applicationRepository;

    @Override
    public DocumentSubmission upload(DocumentUploadRequest request) {

        Application application = applicationRepository.findById(request.getApplicationId())
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));

        DocumentSubmission document = DocumentSubmission.builder()
                .application(application)
                .documentType(request.getDocumentType())
                .documentUrl(request.getDocumentUrl())
                .status(DocumentStatus.UPLOADED)
                .build();

        return documentRepository.save(document);
    }

    @Override
    public void verify(Long documentId, DocumentStatus status) {

        DocumentSubmission document = documentRepository.findById(documentId)
                .orElseThrow(() -> new IllegalArgumentException("Document not found"));

        document.setStatus(status);
        documentRepository.save(document);
    }
}
