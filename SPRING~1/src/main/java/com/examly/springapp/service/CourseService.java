package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Course;

public interface CourseService {

    Course createCourse(Course course);
    Optional<Course> getById(Long id);
    List<Course>getAll();
    Course updateCourse(Course course,Long id);
    List<Course> findByInstructorInstructorId(Long id);
    List<Course> findByLevel(String level);
}