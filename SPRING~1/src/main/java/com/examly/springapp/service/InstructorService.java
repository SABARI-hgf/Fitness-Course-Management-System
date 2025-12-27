package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Instructor;

public interface InstructorService {

    Instructor addInstructor(Instructor inst);
    List<Instructor> getAllInstructor();
    Instructor getById(Long id);
    Instructor updateInstructor(Long id,Instructor inst);
    Page<Instructor> getAll(int page,int size);
    List<Instructor> findBySpecialization(String specialization);
    void deleteInstructor(Long id);
    
} 