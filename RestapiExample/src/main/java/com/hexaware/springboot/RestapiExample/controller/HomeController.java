package com.hexaware.springboot.RestapiExample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping
	public String helloMessage() {
		return "Welcome to Hexaware";
	}
	

	
}
