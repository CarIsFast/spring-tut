package com.example.studentManagement.service;

import com.example.studentManagement.model.Standard;
import com.example.studentManagement.model.Subject;
import com.example.studentManagement.model.User;
import com.example.studentManagement.repository.StandardRepo;
import com.example.studentManagement.repository.SubjectRepo;
import com.example.studentManagement.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {
    @Autowired
    private SubjectRepo subjectRepo;
    @Autowired
    private StandardRepo standardRepo;

    public List<Subject> getSubject(Integer classId){
        Standard s = standardRepo.findById(classId)
                .orElseThrow(()-> new RuntimeException("Standard not found"));

        return subjectRepo.findByStandardId(classId);
    }

}
