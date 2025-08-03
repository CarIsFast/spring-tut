package com.example.studentManagement.service;

import com.example.studentManagement.model.Standard;
import com.example.studentManagement.repository.StandardRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StandardService {
    @Autowired
    private StandardRepo standardRepo;

}
