package com.student.controller;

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

import com.student.model.Book;
import com.student.service.RestTemplateService;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private RestTemplateService resTempService;

	
	@PostMapping("/addBook")
	public ResponseEntity<Book> createBook(@RequestBody Book book) {
		return resTempService.createBook(book);
	}
	
	@PostMapping("/addAllBooks")
	public ResponseEntity<List<Book>>  addAllBooks(@RequestBody List<Book> books) {
		return resTempService.addAllBooks(books);

	}
	
	@DeleteMapping("/deleteBook")
	public ResponseEntity<Book>deleteBook(@RequestBody Book book){
		return resTempService.deleteBook(book);
	}
	
	@PutMapping("/updateBook")
	public ResponseEntity<Book> updateBook(@RequestBody Book book){
		return resTempService.updateBook(book);
	}
	
	@GetMapping("/getBook/{id}")
	public ResponseEntity<Book>getBookById(@PathVariable String id){
		return resTempService.getBookById(id);
	}
	
	@GetMapping("/getAllBooks")
	public ResponseEntity<List<Book>> getAllBooks(){
		return resTempService.getAllBooks();
		
	}

}
