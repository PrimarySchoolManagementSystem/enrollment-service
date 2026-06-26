package com.schoolManagementSys.enrollmentService.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter@Setter
public class GradeClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // A, B, C
    private int classCapacity;

    @ManyToOne
    private Grade grade; // we have already defined this relationship in Grade Class why then add Grade here too?
}
