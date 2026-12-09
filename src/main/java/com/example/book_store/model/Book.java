package com.example.book_store.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Book {

	@Id
	private Integer bookId;
	private String bookName;
	private String author;
	private String category;
	private String imgUrl;
	private float price;
	private Integer stockCount;
	
	

	public Book(Integer bookId, String bookName, String author, String category, String imgUrl, float price,
			Integer stockCount) {
		
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.category = category;
		this.imgUrl = imgUrl;
		this.price = price;
		this.stockCount = stockCount;
	}


	public String getImgUrl() {
		return imgUrl;
	}


	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}


	public Book() {
		
	}


	public Integer getBookId() {
		return bookId;
	}

	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public Integer getStockCount() {
		return stockCount;
	}

	public void setStockCount(Integer stockCount) {
		this.stockCount = stockCount;
	}


	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	

	
	
}
