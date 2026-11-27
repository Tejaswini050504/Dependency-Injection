package com.training.di.repository;
import com.training.di.model.*;

public interface StudentRepository{
	void save(Student student);
	void findAll();
}
