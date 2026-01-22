package com.example.demo;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {
	@Autowired
	HotelRepository hrep;
	
	//define a getMapping to display all hotels
	@GetMapping("/getall")
	public List<Hotel> getAll()
	{
		return hrep.getAll();
	}
	@GetMapping("/gethotel/{hid}")
	public List<Hotel> getById(@PathVariable("hid") String hid)
	{
		return hrep.getById(hid);
	}
}
