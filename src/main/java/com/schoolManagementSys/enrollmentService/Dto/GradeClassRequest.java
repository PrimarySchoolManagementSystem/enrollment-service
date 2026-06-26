package com.schoolManagementSys.enrollmentService.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GradeClassRequest {
    private Long gradeId;

    private String name; // A, B, Red, Blue

    private int classCapacity;
}
