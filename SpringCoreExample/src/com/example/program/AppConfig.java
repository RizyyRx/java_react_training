package com.example.program;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

	@Bean
	public Employee myemployee() {
		Employee e1 = new Employee();
		e1.setEmpid(201);
		e1.setEmpname("parker");
		e1.setDepartment(depart()); //ref ing the depart bean here
		return e1;
	}
	
	@Bean
	public Department depart() {
		return new Department();
	}
}
