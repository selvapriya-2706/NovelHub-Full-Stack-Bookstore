package com.example.book_store.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.book_store.model.Book;
import com.example.book_store.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository bookrepo;

	@Override
	public List<Book> getAllBooks() {
	    return bookrepo.findAll();
	}

	@Override
	public Optional<Book> searchBook(int id) {
		// TODO Auto-generated method stub
		return bookrepo.findById(id);
	}

	@Override
	public Book addNewBook(Book newBook) {
		// TODO Auto-generated method stub
		return bookrepo.save(newBook);
	}

	@Override
	public void deleteBook(int id) {
		// TODO Auto-generated method stub
		bookrepo.deleteById(id);
	}

	@Override
	public List<Book> getBooksByauthor(String author) {
		// TODO Auto-generated method stub
		return bookrepo.findByAuthor(author);
	}

	@Override
	public List<Book> getBookByPriceGreaterThan(float price) {
		// TODO Auto-generated method stub
		return bookrepo.findByPriceGreaterThan(price);
	}

	@Override
	public List<Book> getBookByAuthorAndCategory(String author, String category) {
		// TODO Auto-generated method stub
		return bookrepo.findByAuthorAndCategory(author, category);
	}

	@Override
	public List<Book> searchBooks(String bookName) {
		// TODO Auto-generated method stub
		return bookrepo.findByBookNameContainingIgnoreCase(bookName);
	}

	
	
}
