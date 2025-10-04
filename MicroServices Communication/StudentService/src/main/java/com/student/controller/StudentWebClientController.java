package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.model.Book;
import com.student.service.WebClientService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/studentWebClient")
public class StudentWebClientController {
	
	@Autowired
	private WebClientService webClientService;
	
	@PostMapping("/addBook")
	public Mono<Book> createBook(@RequestBody Book book) {
		return webClientService.createBook(book);
	}
	
	@PostMapping("/addAllBooks")
	public Mono<List>  addAllBooks(@RequestBody List<Book> books) {
		return webClientService.addAllBooks(books);

	}
	
	@DeleteMapping("/deleteBook")
	public Mono<Book> deleteBook(@RequestBody Book book){
		return webClientService.deleteBook(book);
	}
	
	@PutMapping("/updateBook")
	public Mono<Book> updateBook(@RequestBody Book book){
		return webClientService.updateBook(book);
	}
	
	@GetMapping("/getBook/{id}")
	public Mono<Book> getBookById(@PathVariable String id){
		return webClientService.getBookById(id);
	}
	
	@GetMapping("/getAllBooks")
	public Mono<List> getAllBooks(){
		return webClientService.getAllBooks();
		
	}

}
