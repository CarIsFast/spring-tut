package com.example.studentManagement.repository;

import com.example.studentManagement.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface SubjectRepo extends JpaRepository<Subject, Integer> {
    public List<Subject> findByStandardId(Integer ClassId);
}
