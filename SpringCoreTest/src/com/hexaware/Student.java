package com.hexaware;

public class Student {
	
	int id;
	String name;
	Department dept; // DI dependency injection
	
	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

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


	
	public Student() {
		System.out.println("Student obj is created - Default const");
	}
	
	public Student(int id,String name) {
		System.out.println("Student obj is created - Parameterized const");
		this.id = id;
		this.name = name;
	}
	
	public void display() {
		System.out.println(id + " "+ name);
	}
}
