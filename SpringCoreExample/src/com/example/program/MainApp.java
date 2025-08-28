package com.example.program;

import org.springframework.context.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		
		//Container - Application context
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Employee e1 = context.getBean("myemployee",Employee.class);
		System.out.println(e1.getEmpid()+" "+e1.getEmpname());
	}
}
