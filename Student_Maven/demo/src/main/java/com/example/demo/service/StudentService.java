package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // =========================
    // ADD STUDENT
    // =========================
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    // =========================
    // GET ALL STUDENTS
    // =========================
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // =========================
    // SORT BY ID (ASC)
    // =========================
    public List<Student> getStudentsSortedById() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    // =========================
    // SORT BY FIRST NAME (ASC)
    // =========================
    public List<Student> getStudentsSortedByFirstName() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "firstName"));
    }

    // =========================
    // SORT BY DATE OF JOINING (ASC)
    // =========================
    public List<Student> getStudentsSortedByDate() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "dateOfJoining"));
    }

    // =========================
    // UPDATE STUDENT (Partial Update Safe)
    // =========================
    public Student updateStudent(int id, Student updatedStudent) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        // Update only if not null AND not blank (for strings)

        if (updatedStudent.getFirstName() != null &&
            !updatedStudent.getFirstName().isBlank()) {
            student.setFirstName(updatedStudent.getFirstName());
        }

        if (updatedStudent.getLastName() != null &&
            !updatedStudent.getLastName().isBlank()) {
            student.setLastName(updatedStudent.getLastName());
        }

        if (updatedStudent.getType() != null &&
            !updatedStudent.getType().isBlank()) {
            student.setType(updatedStudent.getType());
        }

        if (updatedStudent.getDateOfJoining() != null) {
            student.setDateOfJoining(updatedStudent.getDateOfJoining());
        }

        return repository.save(student);
    }

    // =========================
    // DELETE STUDENT (Returns Deleted Student)
    // =========================
    public Student deleteStudent(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        repository.deleteById(id);

        return student;
    }
}
