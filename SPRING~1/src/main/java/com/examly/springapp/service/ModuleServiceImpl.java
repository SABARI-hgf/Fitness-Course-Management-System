package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Module;
import com.examly.springapp.repository.ModuleRepo;

@Service
public class ModuleServiceImpl implements ModuleService{
    
    private final ModuleRepo moduleRepo;

    public ModuleServiceImpl(ModuleRepo moduleRepo) {
        this.moduleRepo = moduleRepo;
    }

    @Override
    public Module createModule(Module module){
        return moduleRepo.save(module);
    }

    @Override
    public List<Module> findAll(){
        return moduleRepo.findAll();
    }
    
    @Override
    public Module updateModule(Module module,Long id){
        Module newModule = moduleRepo.findById(id).orElseThrow(()-> new RuntimeException());
        newModule.setCourse(module.getCourse());
        newModule.setDescription(module.getDescription());
        newModule.setModuleName(module.getModuleName());

        return moduleRepo.save(newModule);
    }
}