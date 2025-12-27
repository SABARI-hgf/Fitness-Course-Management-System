package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Student;
import com.examly.springapp.service.StudentServiceImpl;


@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    public final StudentServiceImpl stdService;

    public StudentController(StudentServiceImpl stdService) {
        this.stdService = stdService;
    }

    @DeleteMapping
    public void a(@PathVariable Long id){}

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student newStd = stdService.createStudent(student);
        return ResponseEntity.status(201).body(newStd);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> newStd = stdService.getAllStudents();
        return ResponseEntity.ok(newStd);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id){
        Student newStd = stdService.getById(id);
        return ResponseEntity.ok(newStd);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student student){
        Student newStudent = stdService.updateStudent(id, student);
        return ResponseEntity.ok(newStudent);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Optional<Student>> findByEmail(@PathVariable String email){
        Optional<Student> val=stdService.findByEmail(email);
        return ResponseEntity.status(200).body(val);
    }

}
