package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Student;

public interface StudentService {

    Student createStudent(Student std);
    List<Student> getAllStudents();
    Student getById(Long id);
    Student updateStudent(Long id,Student student);
    Optional<Student> findByEmail(String email);
    
}