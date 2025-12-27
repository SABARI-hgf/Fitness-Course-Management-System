package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Enrollment;
import com.examly.springapp.service.EnrollmentServiceImpl;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    

    public final EnrollmentServiceImpl enSer;

    public EnrollmentController(EnrollmentServiceImpl enSer) {
        this.enSer = enSer;
    }

    @PutMapping
    public ResponseEntity<Enrollment> createEnrollment(@RequestBody Enrollment enrollment){
        Enrollment newEnrollment = enSer.createEnrollment(enrollment);
        return ResponseEntity.status(201).body(newEnrollment);
    }

    @GetMapping
    public ResponseEntity<List<Enrollment>> findAll(){
        return ResponseEntity.ok(enSer.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Enrollment>> findbyId(@PathVariable Long id){
        Optional<Enrollment> newEnrollments= enSer.findById(id);
        return ResponseEntity.ok(newEnrollments);
    }
    

    
}
