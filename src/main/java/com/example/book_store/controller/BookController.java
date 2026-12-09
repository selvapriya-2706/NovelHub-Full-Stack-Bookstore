package com.example.book_store.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.book_store.model.Book;
import com.example.book_store.service.BookService;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class BookController {

	@Autowired
	private BookService bkService;
	
	@GetMapping("/api/books")
	public List<Book> apiForgetAllBoooks()
	{
		return bkService.getAllBooks();
	}
	
	@GetMapping("/api/books/{id}")
	public Optional apiForSearchById(@PathVariable int id)
	{
		Optional<Book> opt = bkService.searchBook(id);
		if(opt.isEmpty())
			return Optional.ofNullable(new Book());
		return opt;
	}

	@PostMapping("/api/books/")
	public Book apiforAddBook(@RequestBody Book book)//here object created
	{
		Optional<Book> opt=bkService.searchBook(book.getBookId());
		if(opt.isEmpty())
			return bkService.addNewBook(book);
		return new Book();
		
	}
	
	@PutMapping("api/books/{id}")
	public Book apiForEditBook(@PathVariable int id, @RequestBody Book book)
	{
		Optional<Book> opt = bkService.searchBook(id);
		if(opt.isPresent())
			return bkService.addNewBook(book);
		return new Book();
	}
	
	@DeleteMapping("/api/books/{id}")
	public Optional<Book> apifordeleteBook(@PathVariable int id)
	{
		Optional<Book> opt=bkService.searchBook(id);
		if(opt.isPresent()) {
			bkService.deleteBook(id);
			return opt;
			
		}
		return opt;
	}
	
	
	//localhost:8080/api/books/filter?author=name
	@GetMapping("/api/books/filter")
	public List<Book> apiForGetBookByAuthor(@RequestParam String author)
	{
		return bkService.getBooksByauthor(author);
	}
	
	//localhost:8080/api/books/filter?price>?
	@GetMapping("/api/books/price-filter")
	public List<Book> apiForBooksByPriceGreaterThan(@RequestParam float price)
	{
		return bkService.getBookByPriceGreaterThan(price);
	}
	
	
	//localhost:8080/api/books/book-filter?author=?&category=
	@GetMapping("/api/books/book-filter")
	public List<Book> apiForBooksByAuthorAndCategory(@RequestParam String author, @RequestParam String category)
	{
		return bkService.getBookByAuthorAndCategory(author, category);
	}
	
	//localhost:8080/api/books/search?bookName=___
	@GetMapping("/api/books/search")
	public  List<Book> apiForSearchBooks(@RequestParam String bookName)
	{
		return bkService.searchBooks(bookName);
	}	
}
