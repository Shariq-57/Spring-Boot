package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class BookService {

	public String sendMessage() {
		return "Hello Guys Get()";
	}
	
	public boolean addBook() {
		System.out.println("Book Add");
		return true;
	}
	
	public int createBook() {
		return 123;
	}
}
