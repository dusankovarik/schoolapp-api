package com.vsb.austra.Magistri12_25.controller;

import com.vsb.austra.Magistri12_25.dto.StudentDTO;
import com.vsb.austra.Magistri12_25.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    private StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    //@GetMapping({"/students", "/students/"})
    //@RequestMapping(value = "/students", method = RequestMethod.GET)
    public List<StudentDTO> getStudents() {
        return studentService.getStudents();
    }

    @PostMapping("/students")
    public StudentDTO addStudent(@RequestBody StudentDTO newStudent) {
        return studentService.addStudent(newStudent);
    }

    @PutMapping("/students/{studentId}")
    public StudentDTO editStudent(@PathVariable Integer studentId, @RequestBody StudentDTO editedStudent){
        return studentService.editStudent(studentId, editedStudent);
    }

    @DeleteMapping("/students/{studentId}")
    public StudentDTO deleteStudent(@PathVariable int studentId){
        return studentService.deleteStudent(studentId);
    }
}
