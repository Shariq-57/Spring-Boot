package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

@RestController
@RequestMapping("book")
public class BookController {

	@Autowired
	private BookService bookService;
	
	@GetMapping("/getAll")
	public List<Book> getAll() {
		List<Book> list = bookService.getBooks();
		
		return list;
	}
	
	@PostMapping("/addBook")
	public String addAll(@RequestBody Book book){
		return bookService.addBook(book);
	}
	
}
