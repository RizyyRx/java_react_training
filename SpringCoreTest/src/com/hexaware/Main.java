package com.hexaware;
import org.springframework.context.*;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	
	public static void main(String[] args) {
		
		// Container - ApplicationContext
		ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
		
//		Student s1 = (Student) context.getBean("stu");
//		s1.display();
//		s1.getDept().display();
//		
//		Department d1 = (Department) context.getBean("dept");
//		d1.display();
		
	}
}
