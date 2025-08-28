package com.example.program;

public class Employee {
	public Employee() {
		System.out.println("object is created by java based configuration");
	}
	
	private Department department; //DI done here
	private int empid;
	private String empname;

	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		department.display();
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}

	
}
