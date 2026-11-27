package com.training.di.service;
import com.training.di.model.*;
import com.training.di.repository.*;

public class StudentService {
	private StudentRepository studentRepository;

	//Constructor Injection
	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}
	
	public void registerStudent(Student student) {
		System.out.println("Student Registartion is started....");
		studentRepository.save(student);
		System.out.println("Student registration completed!");
	}
	
	//this is new method of this class
	public void displayStudent() {
		studentRepository.findAll();
	}
}
