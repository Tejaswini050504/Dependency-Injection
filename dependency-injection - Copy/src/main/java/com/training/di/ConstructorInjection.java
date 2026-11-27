package com.training.di;
import com.training.di.model.*;
import com.training.di.repository.*;
import com.training.di.service.*;

public class ConstructorInjection {
	public static void main(String[] args) {
		//1. Create repository object
		StudentRepository repository = new MySQLStudentRepository();
		                  //OR
		//For differnt database only change the repository---
		//--StudentRepository repository = new OracleStudentRepository();
		
		//2. Inject Dependency- repository ko inject kiya service ke andar
		StudentService service = new StudentService(repository);
		
		//3. Create Student
		Student student = new Student(101, "Tejaswini", 66.7);
		
		//4. Execute bussiness operation
		service.registerStudent(student);
		
		System.out.println("----------------------------------------");
		service.displayStudent();
		//This displayStudent is of serice method and it will call findAll()
	}
}
