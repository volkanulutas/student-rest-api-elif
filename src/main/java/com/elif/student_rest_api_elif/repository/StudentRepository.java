package com.elif.student_rest_api_elif.repository;

import com.elif.student_rest_api_elif.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentId(int studentId);


    boolean existsByStudentId(int studentId);
}
