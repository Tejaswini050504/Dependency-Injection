package com.training.di;
import com.training.di.model.*;
import com.training.di.repository.*;
import com.training.di.service.*;

public class SetterInjectionMain {
	public static void main(String[] args) {
		//1. Create Service Object
		StudentSetterService service = new StudentSetterService();
		
		//2. Create Dependency
		StudentRepository repository = new MySQLStudentRepository();
		
		//3. Inject Dependency through Setter
		service.setRepository(repository);
		
		//4. Create Student
		Student student = new Student(102, "Sarthak", 89.56);
		
		//5. Execute
		service.registerStudent(student);
	}
}
