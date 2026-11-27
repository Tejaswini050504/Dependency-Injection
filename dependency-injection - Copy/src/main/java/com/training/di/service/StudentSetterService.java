package com.training.di.service;

import com.training.di.model.*;
import com.training.di.repository.*;

public class StudentSetterService {

    private StudentRepository repository;

    // Setter Injection
    public void setRepository(StudentRepository repository) {
        this.repository = repository;
    }

    public void registerStudent(Student student) {

        if (repository == null) {
            throw new IllegalStateException("Repository Dependency is empty");
        }

        repository.save(student);
        
    }
}