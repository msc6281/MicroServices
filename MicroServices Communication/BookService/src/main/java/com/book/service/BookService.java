package com.book.service;

import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.book.entity.Book;
import com.book.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository bookRepo;

	public Book createBook(Book book) {
		
		return bookRepo.save(book);
	}

	public ResponseEntity<Book> deleteBook(Book book) {
		 bookRepo.delete(book);
		 return new ResponseEntity<>(book,HttpStatus.ACCEPTED);
	}
	
	public List<Book> addAllBooks (List<Book> books){
		return bookRepo.saveAll(books);
		
	}

	public ResponseEntity<Book> updateBook(Book book) {
		
		Book ebook = bookRepo.findById(book.getId()).orElse(null);
		
		if(Objects.nonNull(ebook)) {
			ebook.setName(book.getName());
			ebook.setDescription(book.getDescription());
			ebook.setAuthor(book.getAuthor());
			return new ResponseEntity<>(bookRepo.save(book), HttpStatus.ACCEPTED);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	public ResponseEntity<Book> getBookById(int id) {
		
		Book book = bookRepo.findById(id).orElse(null);
		
		if(book != null) {
			return new ResponseEntity<>(bookRepo.save(book), HttpStatus.ACCEPTED);
		}
		
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	public List<Book> getAllBooks() {
	
		return bookRepo.findAll();
	}

}
