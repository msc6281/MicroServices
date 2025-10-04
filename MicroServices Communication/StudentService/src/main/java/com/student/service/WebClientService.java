package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.RequestBodySpec;

import com.student.model.Book;

import reactor.core.publisher.Mono;

@Service
public class WebClientService {
	
	@Autowired
    private WebClient.Builder webClientBuilder;
	
	//@Value("${book.service.url}")
	private String bookServiceUrl ="http://book-service/book";
  
	public Mono<Book> createBook(Book book){
		return webClientBuilder.build()
				.post()
				.uri(bookServiceUrl+"/create")
				.contentType(MediaType.APPLICATION_JSON)
				.body(BodyInserters.fromValue(book))
				.retrieve()
				.bodyToMono(Book.class);		
	}
	

	public Mono<List> addAllBooks(List<Book> books){
		return webClientBuilder.build()
				.post()
				.uri(bookServiceUrl+"/addAll")
				.contentType(MediaType.APPLICATION_JSON)
				.body(BodyInserters.fromValue(books))
				.retrieve()
				.bodyToMono(List.class);
		
	}
	

	public Mono<Book>deleteBook(Book book){
		return ((RequestBodySpec)  webClientBuilder.build()
				.delete()
				.uri(bookServiceUrl+"/delete"))
				.contentType(MediaType.APPLICATION_JSON)
				.body(BodyInserters.fromValue(book))
				.retrieve()
				.bodyToMono(Book.class);
		
	}
	

	public Mono<Book> updateBook(@RequestBody Book book){
		return webClientBuilder.build()
				.put()
				.uri(bookServiceUrl+"/update")
				.contentType(MediaType.APPLICATION_JSON)
				.body(BodyInserters.fromValue(book))
				.retrieve()
				.bodyToMono(Book.class);
	 }
	

	public Mono<Book>getBookById(String id){
		return webClientBuilder.build()
				.get()
				.uri(bookServiceUrl+"/get/"+id)
				.retrieve()
				.bodyToMono(Book.class);
	}
	
	
	public Mono<List> getAllBooks(){
		return webClientBuilder.build()
				.get()
				.uri(bookServiceUrl+"/get/allBooks")
				.retrieve()
				.bodyToMono(List.class);
	}

}
