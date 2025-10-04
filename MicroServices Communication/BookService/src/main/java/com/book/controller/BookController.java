package com.book.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.book.entity.Book;
import com.book.service.BookService;

@RestController
@RequestMapping("/book")
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@PostMapping("/create")
	public Book createBook(@RequestBody Book book) {
		return bookService.createBook(book);
		
	}
	
	@PostMapping("/addAll")
	public List<Book> addAllBooks(@RequestBody List<Book>books){
		return bookService.addAllBooks(books);
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<Book>  deleteBook(@RequestBody Book book) {
		 return bookService.deleteBook(book);
		
	}
	
	@PutMapping("/update")
	public ResponseEntity<Book> updateBook(@RequestBody Book book) {
		return bookService.updateBook(book);
		
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable int id) {
		return bookService.getBookById(id);
	}
	
	@GetMapping("/get/allBooks")
	public List<Book> getAllBooks(){
		return bookService.getAllBooks();
		
	}

}
