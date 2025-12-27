package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Student;
import com.examly.springapp.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService{
    
    public final StudentRepo studentRepo;

    public StudentServiceImpl(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @Override
    public Student createStudent(Student std){
        return studentRepo.save(std);
    }

    @Override
    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    @Override
    public Student getById(Long id){
        return studentRepo.findById(id).orElseThrow(null);
    }

    @Override
    public Student updateStudent(Long id,Student student){
        Student newStudent = studentRepo.findById(id).orElseThrow(null);
        newStudent.setStudentName(student.getStudentName());
        newStudent.setAddress(student.getAddress());
        newStudent.setEmail(student.getEmail());
        newStudent.setPhoneNumber(student.getPhoneNumber());
        return studentRepo.save(newStudent);

    }

    @Override
    public Optional<Student> findByEmail(String email){
        return studentRepo.findByEmail(email);
    }
}
