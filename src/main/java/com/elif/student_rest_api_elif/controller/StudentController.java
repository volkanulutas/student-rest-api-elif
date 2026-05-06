package com.elif.student_rest_api_elif.controller;

import com.elif.student_rest_api_elif.model.Student;
import com.elif.student_rest_api_elif.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Öğrenci API", description = "Öğrenci bilgi sistemi işlemleri")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    @Operation(summary = "Tüm öğrencileri listele")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "ID ile öğrenci getir")
    public ResponseEntity<Student> getStudent(
            @PathVariable Long id) {
        return studentService.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Yeni öğrenci ekle")
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student) {
        try {
            Student saved = studentService.addStudent(student);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Öğrenci bilgilerini güncelle")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {
        try {
            Student updated = studentService.updateStudent(id, student);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Öğrenci sil")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
