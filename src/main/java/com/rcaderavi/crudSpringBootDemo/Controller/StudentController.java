package com.rcaderavi.crudSpringBootDemo.Controller;

import com.rcaderavi.crudSpringBootDemo.Entity.StudentEntity;
import com.rcaderavi.crudSpringBootDemo.Service.StudentService;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<StudentEntity> createStudent(
            @Valid @RequestBody StudentEntity student) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createStudent(student));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<StudentEntity>> getAllStudents() {

        return ResponseEntity.ok(service.getAllStudents());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getStudentById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<StudentEntity> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentEntity student) {

        return ResponseEntity.ok(
                service.updateStudent(id, student)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        service.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}