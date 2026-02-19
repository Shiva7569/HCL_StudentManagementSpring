package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // ADD STUDENT
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        return ResponseEntity.ok(service.addStudent(student));
    }

    // GET ALL STUDENTS
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    // SORT BY ID
    @GetMapping("/by-id")
    public ResponseEntity<List<Student>> getById() {
        return ResponseEntity.ok(service.getStudentsSortedById());
    }

    // SORT BY FIRST NAME
    @GetMapping("/by-firstname")
    public ResponseEntity<List<Student>> getByFirstName() {
        return ResponseEntity.ok(service.getStudentsSortedByFirstName());
    }

    // SORT BY DATE
    @GetMapping("/by-date")
    public ResponseEntity<List<Student>> getByDate() {
        return ResponseEntity.ok(service.getStudentsSortedByDate());
    }

    // UPDATE STUDENT
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return ResponseEntity.ok(service.updateStudent(id, student));
    }

    // DELETE STUDENT (returns deleted student info)
    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(@PathVariable int id) {

        Student deletedStudent = service.deleteStudent(id);

        return ResponseEntity.ok(deletedStudent);
    }
}
