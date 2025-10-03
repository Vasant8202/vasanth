package com.example.demo.helloheroku;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Helloheroku {
	@GetMapping("/hello")
	public String home() {
		return "its return from heroku";
		
	}

}
