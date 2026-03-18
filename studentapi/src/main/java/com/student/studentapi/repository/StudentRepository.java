package com.student.studentapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.studentapi.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}