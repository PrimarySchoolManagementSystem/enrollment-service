package com.schoolManagementSys.enrollmentService.Dto;

import com.schoolManagementSys.enrollmentService.model.DocumentType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentUploadRequest {
    private Long applicationId;
    private DocumentType documentType;
//    private String referenceId;
    private String documentUrl;
}
