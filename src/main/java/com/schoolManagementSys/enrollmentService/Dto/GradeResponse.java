package com.schoolManagementSys.enrollmentService.Dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class GradeResponse {
    private Long id;

    private String name;

    private int maxCapacity;
}
