package com.example.studentManagement.controller;

import com.example.studentManagement.model.Subject;
import com.example.studentManagement.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subject")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/getSubject")
    public List<Subject> getSubject(@RequestParam Integer classId){
        return subjectService.getSubject(classId);
    }

}
