//THIS IS A MODEL CLASS

package com.training.di.model;

public class Student {
	private int id;
	private String name;
	private double percentage;
	
	//CONSTRUCTOR
	public Student(int id, String name, double percentage) {
		super();
		this.id = id;
		this.name = name;
		this.percentage = percentage;
	}
	
	//SETTER AND GETTER
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	public void displayStudent() {
		System.out.println("Student Id: "+id);
		System.out.println("Student Name:"+name);
		System.out.println("Student Percentage: "+percentage);
	}
}
