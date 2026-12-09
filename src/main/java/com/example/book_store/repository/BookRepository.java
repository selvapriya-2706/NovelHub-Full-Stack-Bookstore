package com.example.book_store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.book_store.model.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

	
	//select * from book where author=?
	List<Book> findByAuthor(String author);

	
	//select*from book where author=? and category=?
	List<Book> findByAuthorAndCategory(String author, String category);
	
	
	//select * from book where price>?
	List<Book> findByPriceGreaterThan(float price);
	
	//List<Book> findByFirstName(String bookName);
	
	List<Book> findByBookNameContainingIgnoreCase(String bookName);
}
