package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Module;
public interface ModuleService {

    Module createModule(Module module);
    List<Module> findAll();
    Module updateModule(Module module,Long id);
}
