package com.schoolManagementSys.enrollmentService.exception;

public class GradeNotFoundException extends RuntimeException{
    public GradeNotFoundException(String message) {
        super(message);
    }
}
