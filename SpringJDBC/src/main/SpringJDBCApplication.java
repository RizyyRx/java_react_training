package main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringJDBCApplication {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
		DepartmentJdbcTemplate departmentJdbcTemplate = (DepartmentJdbcTemplate) context.getBean("departmentJdbcTemplate");
		
		List<Department> dept = departmentJdbcTemplate.getAllDepartments();
        System.out.println("Current State of employee table -");
        System.out.println(dept);
	}
}	
