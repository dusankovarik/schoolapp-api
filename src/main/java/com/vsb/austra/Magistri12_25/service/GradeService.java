package com.vsb.austra.Magistri12_25.service;

import com.vsb.austra.Magistri12_25.dto.GradeDTO;
import com.vsb.austra.Magistri12_25.entity.GradeEntity;
import com.vsb.austra.Magistri12_25.entity.StudentEntity;
import com.vsb.austra.Magistri12_25.entity.SubjectEntity;
import com.vsb.austra.Magistri12_25.mapper.GradeMapper;
import com.vsb.austra.Magistri12_25.repository.GradeRepository;
import com.vsb.austra.Magistri12_25.repository.StudentRepository;
import com.vsb.austra.Magistri12_25.repository.SubjectRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GradeService {
    private GradeMapper gradeMapper;
    private GradeRepository gradeRepository;
    private SubjectRepository subjectRepository;
    private StudentRepository studentRepository;

    @Autowired
    public GradeService(GradeMapper gradeMapper, GradeRepository gradeRepository, SubjectRepository subjectRepository, StudentRepository studentRepository) {
        this.gradeMapper = gradeMapper;
        this.gradeRepository = gradeRepository;
        this.subjectRepository = subjectRepository;
        this.studentRepository = studentRepository;
    }

    public List<GradeDTO> getGrades() {
        List<GradeDTO> gradeDtos = new ArrayList<>();
        for (GradeEntity entity : gradeRepository.findAll()) {
            GradeDTO dto = gradeMapper.toDto(entity);
            gradeDtos.add(dto);
        }
        return gradeDtos;
    }

    public GradeDTO addGrade(GradeDTO gradeDTO) {
        GradeEntity newGrade = gradeMapper.toEntity(gradeDTO);
//        SubjectEntity entity = subjectRepository.findById(gradeDTO.getStudentId()).orElseThrow(EntityNotFoundException::new);
        if (!subjectRepository.existsById(gradeDTO.getSubjectId())) {
            throw new EntityNotFoundException("Subject not found");
        }
        SubjectEntity subject = subjectRepository.getReferenceById(gradeDTO.getSubjectId());
        newGrade.setSubject(subject);
        StudentEntity student = studentRepository.findById(gradeDTO.getStudentId()).orElseThrow(EntityNotFoundException::new);
        newGrade.setStudent(student);
        GradeEntity savedGrade = gradeRepository.save(newGrade);
        return gradeMapper.toDto(savedGrade);
    }

    public GradeDTO editGrade(int gradeId, GradeDTO editedGrade) {
        editedGrade.setId(gradeId);
        GradeEntity entity = gradeRepository.getReferenceById(gradeId);
        gradeMapper.updateEntity(editedGrade, entity);

        if (!subjectRepository.existsById(editedGrade.getSubjectId())) {
            throw new EntityNotFoundException("Grade not found");
        }

        SubjectEntity subject = subjectRepository.getReferenceById(editedGrade.getSubjectId());
        entity.setSubject(subject);
        StudentEntity student = studentRepository.findById(editedGrade.getStudentId()).orElseThrow(EntityNotFoundException::new);
        entity.setStudent(student);
        GradeEntity savedEntity = gradeRepository.save(entity);
        return gradeMapper.toDto(savedEntity);
    }

    public GradeDTO removeGrade(int gradeId) {
        GradeEntity gradeToRemove = gradeRepository.getReferenceById(gradeId);
        GradeDTO deletedGrade = gradeMapper.toDto(gradeToRemove);
        gradeRepository.delete(gradeToRemove);
        return deletedGrade;
    }
}
