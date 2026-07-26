package com.cognizant.uams.repository;

import com.cognizant.uams.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // JpaRepository automatically gives us save(), findById(), findAll(), and deleteById()
}