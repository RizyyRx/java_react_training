package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyController {

	@Autowired
	private Student myStud; //DI
	
	public void process() {
		myStud.getStudent();
	}
}
