package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorServiceImpl;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    public final InstructorServiceImpl instSer;

    public InstructorController(InstructorServiceImpl instSer) {
        this.instSer = instSer;
    }

    
    @PostMapping
    public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor inst){
                Instructor newInst = instSer.addInstructor(inst);
                return ResponseEntity.status(201).body(newInst);
    }
    
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructor(){
        List<Instructor> newlis = instSer.getAllInstructor();

        if(newlis.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(newlis);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getById(@PathVariable Long id){
            return ResponseEntity.ok(instSer.getById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor){
        Instructor newinst= instSer.updateInstructor(id,instructor);
        return ResponseEntity.ok(newinst);
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Instructor>> getAll(@PathVariable int page,@PathVariable int size){
        return ResponseEntity.ok(instSer.getAll(page, size));
    }


    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> findBySpecialization(@PathVariable String specialization){
        List<Instructor> newSpe = instSer.findBySpecialization(specialization);
        if(newSpe.isEmpty()){
            return ResponseEntity.status(404).body("No instructors found with specialization: "+specialization);
        }
        return ResponseEntity.ok(newSpe);
    }
    @DeleteMapping("/{id}")
    public void deleteInstructor(@PathVariable Long id){
        instSer.deleteInstructor(id);
    }
}
