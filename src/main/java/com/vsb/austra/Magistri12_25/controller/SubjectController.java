package com.vsb.austra.Magistri12_25.controller;

import com.vsb.austra.Magistri12_25.dto.SubjectDTO;
import com.vsb.austra.Magistri12_25.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubjectController {
    private SubjectService subjectService;

    @Autowired
    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping({"/subjects", "/subjects/"})
    public List<SubjectDTO> getSubjects() {
        return subjectService.getSubjects();
    }

    @GetMapping("/subjects/{name}")
    public SubjectDTO getSubjectByName(@PathVariable String name) {
        return subjectService.getSubjectByName(name);
    }

    @PostMapping({"/subjects", "/subjects/"})
    public SubjectDTO addSubject(@RequestBody SubjectDTO subjectDTO){
        return subjectService.addSubject(subjectDTO);
    }

    @PutMapping("/Subjects/{subjectId}")
    public SubjectDTO editSubject(@PathVariable Integer subjectId, @RequestBody SubjectDTO subjectDTO){
        return subjectService.editSubject(subjectId, subjectDTO);
    }
    @DeleteMapping("/Subjects/{subjectId}")
    public SubjectDTO deleteSubject(@PathVariable int subjectId){
        return subjectService.removeSubject(subjectId);
    }
}
