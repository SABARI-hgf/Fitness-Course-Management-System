package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Enrollment;
import com.examly.springapp.repository.EnrollmentRepo;

@Service
public class EnrollmentServiceImpl implements EnrollmentService{

    private final EnrollmentRepo enrollmentRepo;

    public EnrollmentServiceImpl(EnrollmentRepo enrollmentRepo) {
        this.enrollmentRepo = enrollmentRepo;
    }

    @Override
    public Enrollment createEnrollment(Enrollment enrollment){
        return enrollmentRepo.save(enrollment);
    }

    @Override
    public Optional<Enrollment> findById(Long id){
        return enrollmentRepo.findById(id);
    }
    
    @Override
    public List<Enrollment> findAll(){
        return enrollmentRepo.findAll();
    }
}
