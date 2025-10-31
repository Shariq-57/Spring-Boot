package com.example.demo.restApi;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Data {

	@GetMapping("/rout")
	public String phone() {
		return "Phone data is present";
	}

	@PostMapping("/rout")
	public String car() {
		return "Car in a Post method";
	}
	
	@DeleteMapping("/rout")
	public String bike() {
		return "Bike in a Delete method";
	}
	
	@PutMapping("/rout")
	public String ev() {
		return "Ev in a Put method";
	}
}
