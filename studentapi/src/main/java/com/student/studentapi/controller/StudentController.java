package com.student.studentapi.controller;

import com.student.studentapi.exception.InvalidInputException;
import com.student.studentapi.exception.StudentNotFoundException;
import com.student.studentapi.model.Student;
import com.student.studentapi.repository.StudentRepository;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository repo;

    public StudentController(StudentRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid ID format. Must be a number.");
        }

        return repo.findById(studentId)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: " + studentId));
    }
}