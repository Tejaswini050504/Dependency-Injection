//This is also implementation but using differnt database

package com.training.di.repository;
import com.training.di.model.*;

public class OracleStudentRepository implements StudentRepository{
	
	@Override
	public void save(Student student) {
		System.out.println("saving student in Oracle database");
		student.displayStudent();
	}

	@Override
	public void findAll() {
		System.out.println("Fecting student from Oracle database");		
	}
	
	
}
