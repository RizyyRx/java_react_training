package com.hexaware;

public class Department {
	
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

	int id;
	String name;
	
	public Department() {
		System.out.println("Department obj is created - Default const");
	}
	
	public void display() {
		System.out.println(id+" "+name);
	}
}
