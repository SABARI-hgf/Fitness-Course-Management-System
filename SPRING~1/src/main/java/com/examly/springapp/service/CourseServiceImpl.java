package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService{
    public final CourseRepo courseRepo;

    public CourseServiceImpl(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }

    @Override
    public Course createCourse(Course course){
        return courseRepo.save(course);
    }

    @Override    
    public Optional<Course> getById(Long id){
        return courseRepo.findById(id);
    }

    @Override  
    public List<Course>getAll(){
        return courseRepo.findAll();
    }

    @Override  
    public Course updateCourse(Course course,Long id){
        Course newCourse = courseRepo.findById(id).orElseThrow(null);
        newCourse.setCourseName(course.getCourseName());
        newCourse.setDescription(course.getDescription());
        newCourse.setDuration(course.getDuration());
        newCourse.setLevel(course.getLevel());

        return courseRepo.save(newCourse);
    }

    @Override  
    public List<Course> findByInstructorInstructorId(Long id){
        return courseRepo.findByInstructorInstructorId(id);
    }

    @Override  
    public List<Course> findByLevel(String level){
        return courseRepo.findByLevel(level);
    }
}
