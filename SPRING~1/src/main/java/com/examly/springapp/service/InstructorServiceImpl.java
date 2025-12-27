package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService{
    
    private final InstructorRepo instrepo;

  

    public InstructorServiceImpl(InstructorRepo instrepo) {
        this.instrepo = instrepo;
    }  

    @Override
    public Instructor addInstructor(Instructor inst){
        return instrepo.save(inst);
    }

    @Override
    public List<Instructor> getAllInstructor(){
        return instrepo.findAll();
    }

    @Override
    public Instructor getById(Long id){
        return instrepo.findById(id).orElseThrow(() -> new RuntimeException());
    }
    
    @Override
    public Instructor updateInstructor(Long id,Instructor inst){
        Instructor newInst = instrepo.findById(id).orElseThrow(()-> new RuntimeException());

        newInst.setEmail(inst.getEmail());
        newInst.setInstructorName(inst.getInstructorName());
        newInst.setPhoneNumber(inst.getPhoneNumber());
        newInst.setSpecialization(inst.getSpecialization());

        return instrepo.save(newInst);
    }

    @Override
    public Page<Instructor> getAll(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return instrepo.findAll(pageable);
    }

    @Override
    public List<Instructor> findBySpecialization(String specialization){
        return instrepo.findBySpecialization(specialization);
    }

    @Override
    public void deleteInstructor(Long id){
        instrepo.deleteById(id);
    }
}
