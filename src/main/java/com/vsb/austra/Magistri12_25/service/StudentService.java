package com.vsb.austra.Magistri12_25.service;

import com.vsb.austra.Magistri12_25.dto.StudentDTO;
import com.vsb.austra.Magistri12_25.entity.StudentEntity;
import com.vsb.austra.Magistri12_25.mapper.StudentMapper;
import com.vsb.austra.Magistri12_25.repository.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
//@Component
public class StudentService {
    StudentRepository studentRepository;
    StudentMapper studentMapper;

    @Autowired
    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public List<StudentDTO> getStudents() {
        List<StudentEntity> studentEntities = studentRepository.findAll();
        List<StudentDTO> studentDtos = new ArrayList<>();
        for (StudentEntity studentEntity : studentEntities) {
            StudentDTO dto = studentMapper.toDto(studentEntity);
            studentDtos.add(dto);
        }
        return studentDtos;
    }

    public StudentDTO addStudent(StudentDTO newStudent) {
        StudentEntity entity = studentMapper.toEntity(newStudent);
        StudentEntity savedEntity = studentRepository.save(entity);
        StudentDTO returnDto = studentMapper.toDto(savedEntity);
        return returnDto;
    }

    public StudentDTO editStudent(int studentId, StudentDTO studentDTO) {
        if (!studentRepository.existsById(studentId)) {
            throw new EntityNotFoundException("Person with id " + studentId + " was not found");
        }
        StudentEntity entity = studentMapper.toEntity(studentDTO);
        entity.setId(studentId);
        StudentEntity savedEntity = studentRepository.save(entity);
        return studentMapper.toDto(savedEntity);
    }

    public StudentDTO deleteStudent(int studentId) {
//        if (!studentRepository.existsById(studentId)) {
//            throw new EntityNotFoundException("Person with id " + studentId + " was not found");
//        }
//        studentRepository.deleteById(studentId);
        StudentEntity entity = studentRepository.findById(studentId).orElseThrow(() -> new EntityNotFoundException());
        StudentDTO returnDto = studentMapper.toDto(entity);
        studentRepository.delete(entity);
        return returnDto;
    }
}
