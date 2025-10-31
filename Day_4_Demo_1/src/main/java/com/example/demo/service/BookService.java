package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Book;

@Service
public class BookService {
	public static List<Book> list = new ArrayList<>();

	static {
		list.add(new Book(1, "48 rulles of life", "Jone"));
		list.add(new Book(2, "50 rulles of brand", "Dev"));
		list.add(new Book(3, "55 rulles of life", "Kavin"));
		list.add(new Book(4, "84 rulles of life", "Rock"));
	}

	public List<Book> getBooks() {
		return list;
	}

	public String addBook(Book book) {
		list.add(book);
		return "Book added successfully";
	}
}
