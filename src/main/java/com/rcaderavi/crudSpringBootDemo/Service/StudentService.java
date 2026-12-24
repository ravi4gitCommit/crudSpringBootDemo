package com.rcaderavi.crudSpringBootDemo.Service;

import com.rcaderavi.crudSpringBootDemo.Entity.StudentEntity;
import com.rcaderavi.crudSpringBootDemo.Repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public StudentEntity createStudent(StudentEntity student) {
        student.setId(null);
        return repository.save(student);
    }

    // READ ALL
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    // READ BY ID
    public StudentEntity getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found: " + id));
    }

    // UPDATE
    public StudentEntity updateStudent(
            Long id, StudentEntity updatedStudent) {

        StudentEntity existingStudent = getStudentById(id);

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setRollNo(updatedStudent.getRollNo());
        existingStudent.setSubject(updatedStudent.getSubject());

        return repository.save(existingStudent);
    }

    // DELETE
    public void deleteStudent(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Student not found: " + id);
        }

        repository.deleteById(id);
    }
}