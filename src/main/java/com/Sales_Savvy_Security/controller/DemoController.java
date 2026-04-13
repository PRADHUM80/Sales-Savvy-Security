package com.Sales_Savvy_Security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DemoController {
	
	@PostMapping("/hi")
	public String hi ()
	{
		return "HI From Spring Boot";
	}
	
	@GetMapping("/hello")
	public String hello() 
	{
		return "HELLO from Spring Boot";
	}

}
