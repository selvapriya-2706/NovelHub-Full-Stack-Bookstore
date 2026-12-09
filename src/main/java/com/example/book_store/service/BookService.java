package com.example.book_store.service;

import java.util.List;
import java.util.Optional;

import com.example.book_store.model.Book;

public interface BookService {

    List<Book> getAllBooks();
    
    Optional<Book> searchBook(int id);
    
    Book addNewBook(Book newBook);//book singular
    
    void deleteBook(int id);
    
    List<Book> getBooksByauthor(String author);
    
    List<Book> getBookByPriceGreaterThan(float price);
    
    List<Book> getBookByAuthorAndCategory(String author, String category);
    
    List<Book> searchBooks(String bookName);//books plural

}
