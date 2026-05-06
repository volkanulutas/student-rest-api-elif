package com.elif.student_rest_api_elif.service;

import com.elif.student_rest_api_elif.model.Student;
import com.elif.student_rest_api_elif.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;


    public List<Student> getAllStudents() {
        return repository.findAll();
    }


    public Optional<Student> getStudentById(Long id) {
        return repository.findById(id);
    }


    public Student addStudent(Student student) {
        if (repository.existsByStudentId(student.getStudentId())) {
            throw new RuntimeException("Bu studentId zaten kullanılmakta: " + student.getStudentId());
        }
        return repository.save(student);
    }

    public Student updateStudent(Long id, Student updated) {
        Student existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Öğrenci bulunamadı: " + id));

        existing.setName(updated.getName());
        existing.setAge(updated.getAge());
        return repository.save(existing);
    }

    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Öğrenci bulunamadı: " + id);
        }
        repository.deleteById(id);
    }
}
