//This repository implementaion
package com.training.di.repository;
import com.training.di.model.*;

public class MySQLStudentRepository implements StudentRepository {
	@Override
	public void save(Student student) {
		System.out.println("Saving student in mySql database");
		student.displayStudent();
	}
	
	@Override
	public void findAll() {
		System.out.println("Fetching students from MySql DataBase");
	}
}
