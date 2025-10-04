package com.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

import com.student.model.Book;

@Service
public class RestTemplateService {
	
	private static HttpHeaders headers = new HttpHeaders();
	
	//@Value("${book.service.url}")
	private String BASE_URL = "http://book-service/book";
	
	@Autowired
	RestTemplate restTemplate;
	
	public ResponseEntity<Book> createBook(@RequestBody Book book) {
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<Book> requestEntity = new HttpEntity<>(book,headers);
		return restTemplate.exchange(BASE_URL+"/create",HttpMethod.POST,requestEntity,Book.class);
	}
	
	public ResponseEntity<List<Book>> addAllBooks(@RequestBody List<Book> books) {
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<List<Book>> requestEntity = new HttpEntity<>(books,headers);
		return restTemplate.exchange(BASE_URL + "/addAll",HttpMethod.POST,requestEntity,new ParameterizedTypeReference<List<Book>>() {});
	}
	
	public ResponseEntity<Book>deleteBook(@RequestBody Book book){
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<Book> requestEntity = new HttpEntity<>(book,headers);
		return restTemplate.exchange(BASE_URL+"/delete", HttpMethod.DELETE,requestEntity,Book.class);
	}
	
	public ResponseEntity<Book> updateBook(@RequestBody Book book){
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<Book> requestEntity = new HttpEntity<>(book,headers);
		return restTemplate.exchange(BASE_URL+"/update", HttpMethod.PUT,requestEntity,Book.class);
	}
	
	public ResponseEntity<Book>getBookById(@PathVariable String id){
		return restTemplate.getForEntity(BASE_URL+"/get/"+id,Book.class);
	}
	
	public ResponseEntity<List<Book>> getAllBooks(){
		return restTemplate.exchange(BASE_URL+"/get/allBooks", HttpMethod.GET,null, new ParameterizedTypeReference<List<Book>>() {});
		
	}
}
