package com.schoolManagementSys.enrollmentService.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GradeRequest {
    private String name; // Grade 1, Grade 2

    private int maxCapacity;
//    But we will also need to return list of students in each Grade and perhaps per each academic year/term
}
