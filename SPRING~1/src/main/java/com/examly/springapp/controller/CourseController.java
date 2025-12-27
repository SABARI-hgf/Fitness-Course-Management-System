package com.examly.springapp.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Course;
import com.examly.springapp.service.CourseServiceImpl;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    

    public final CourseServiceImpl courSer;

    public CourseController(CourseServiceImpl courSer) {
        this.courSer = courSer;
    }


    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course){
        Course newCourse = courSer.createCourse(course);
        return ResponseEntity.status(201).body(newCourse);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Course>> getById(@PathVariable Long id){
        Optional<Course> newCourse = courSer.getById(id);
            return ResponseEntity.ok(newCourse);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll(){
        return ResponseEntity.status(200).body(courSer.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@RequestBody Course course,@PathVariable Long id){
        Course newCourse = courSer.updateCourse(course,id);
        return ResponseEntity.status(200).body(newCourse);
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<Course>> findByInstructorInstructorId(@PathVariable Long instructorId){
        return ResponseEntity.ok(courSer.findByInstructorInstructorId(instructorId));
    }

    @GetMapping("/level/{level}")
    public ResponseEntity<?> findByLevel(@PathVariable String level){
        List<Course> newCourse = courSer.findByLevel(level);
        if(newCourse.isEmpty()){
            return ResponseEntity.status(204).body("No courses found at level: "+level);
        }
        return ResponseEntity.status(200).body(newCourse);
    }
}
