package com.example.studentManagement.repository;

import com.example.studentManagement.model.Standard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StandardRepo extends JpaRepository<Standard, Integer> {

}
