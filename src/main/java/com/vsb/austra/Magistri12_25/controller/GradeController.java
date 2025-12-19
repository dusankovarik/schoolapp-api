package com.vsb.austra.Magistri12_25.controller;

import com.vsb.austra.Magistri12_25.dto.GradeDTO;
import com.vsb.austra.Magistri12_25.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GradeController {
    private GradeService gradeService;

    @Autowired
    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @GetMapping("/grades")
    public List<GradeDTO> getAllGrades() {
        return gradeService.getGrades();
    }

    @PostMapping("/grades")
    public GradeDTO addGrade(GradeDTO newGrade) {
        return gradeService.addGrade(newGrade);
    }

    @PutMapping("/grades/{gradeId}")
    public GradeDTO editGrade(@PathVariable int gradeId, @RequestBody GradeDTO editedGrade) {
        return gradeService.editGrade(gradeId, editedGrade);
    }

    @DeleteMapping("/grades/{gradeId}")
    public GradeDTO deleteGrade(@PathVariable int gradeId) {
        return gradeService.removeGrade(gradeId);
    }
}
