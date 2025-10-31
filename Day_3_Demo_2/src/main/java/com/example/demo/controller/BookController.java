package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.BookService;

@RestController
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@GetMapping("/message")
	public String getMessage() {
		return bookService.sendMessage();
	}
	
	@PostMapping("/add")
	public boolean bookAdd() {
//		boolean b = bookService.addBook();
//		return b;
		
		return bookService.addBook();
	}
	
	@PutMapping("/create")
	public int bookCreate() {
		// TODO Auto-generated method stub
		return bookService.createBook();
	}
}
