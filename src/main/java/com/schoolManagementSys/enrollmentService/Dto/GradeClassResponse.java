package com.schoolManagementSys.enrollmentService.Dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class GradeClassResponse {
    private Long id;

    private String name;

    private String gradeName;

    private int classCapacity;
}
