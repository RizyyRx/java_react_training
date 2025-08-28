package com.example.program;

import org.springframework.core.ExceptionDepthComparator;

public class Student {
	
	int age;
	// DI- Dependency Injection (We are injecting another class into this class)
	Department depart;
	
	public Student() {
		System.out.println("Student object is created - default constructor");
	}
	
	public Student(int age, Department depart) {
		System.out.println("Student object is created - parameterized constructor");
		this.age = age;
		this.depart = depart;
	}
	
	// returns a Department object
	public Department getDepart() {
		return depart;
	}

	public void setDepart(Department depart) {
		this.depart = depart;
	}


	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void code() {
		System.out.println("code for student begins");
	}
}
