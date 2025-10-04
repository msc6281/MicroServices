package com.student.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.student.model.Book;

//@FeignClient(name = "book-service", url = "${book.service.url}")
@FeignClient(name = "book-service")
public interface FeignClientService {

	@PostMapping("/create")
	public ResponseEntity<Book> createBook(@RequestBody Book book);
	
	@PostMapping("/addAll")
	public ResponseEntity<List<Book>> addAllBooks(@RequestBody List<Book> books);
	
	@DeleteMapping("/delete")
	public ResponseEntity<Book>deleteBook(@RequestBody Book book);
	
	@PutMapping("/update")
	public ResponseEntity<Book> updateBook(@RequestBody Book book);
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Book>getBookById(@PathVariable String id);
	
	@GetMapping("/get/allBooks")
	public ResponseEntity<List<Book>> getAllBooks();

}
