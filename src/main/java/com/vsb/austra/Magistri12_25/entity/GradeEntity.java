package com.vsb.austra.Magistri12_25.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "grade")
@Getter
@Setter
public class GradeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    private StudentEntity student;
    @ManyToOne
    private SubjectEntity subject;
    private int mark;
    private String topic;
}
