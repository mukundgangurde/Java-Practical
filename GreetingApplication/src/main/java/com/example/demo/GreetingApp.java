package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class GreetingApp {
	@GetMapping
	public String mainPage()
	{
		return "<html><body>Welcome to MET</body></html>";
	}
	@GetMapping("/other")
	public String other()
	{
		return "<html><body>Welcome to MET-ICS</body></html>";
	}
}
