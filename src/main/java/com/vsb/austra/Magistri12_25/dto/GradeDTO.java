package com.vsb.austra.Magistri12_25.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeDTO {
    private int id;
    private StudentDTO student;
    private SubjectDTO subject;
    private int studentId;
    private int subjectId;
    private int mark;
    private String topic;
}
