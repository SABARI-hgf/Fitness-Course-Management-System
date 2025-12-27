package com.examly.springapp.controller;

import com.examly.springapp.model.Module;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.service.ModuleServiceImpl;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {
    private final ModuleServiceImpl moduleService;

    public ModuleController(ModuleServiceImpl moduleService) {
        this.moduleService = moduleService;
    }

    @PostMapping
    public ResponseEntity<Module>  createModule(@RequestBody Module module){
        Module newModule = moduleService.createModule(module);
        return ResponseEntity.ok(newModule);
    }

    @GetMapping
    public ResponseEntity<List<Module>> findAll(){
        List<Module> newModule = moduleService.findAll();
        return ResponseEntity.ok(newModule);
    }

    @PutMapping("/{id}")
        public ResponseEntity<Module> updateModule(@RequestBody Module module,@PathVariable Long id){
            Module newModule = moduleService.updateModule(module,id);
            return ResponseEntity.ok(newModule);
        }
}
