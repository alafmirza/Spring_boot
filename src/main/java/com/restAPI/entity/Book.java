package com.restAPI.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="books")
public class Book {
	
	@Id
	private int bookID;
	
	
	private String bookName;
	
    @OneToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
	private Author author;


	public int getBookID() {
		return bookID;
	}


	public void setBookID(int bookID) {
		this.bookID = bookID;
	}


	public String getBookName() {
		return bookName;
	}


	public void setBookName(String bookName) {
		this.bookName = bookName;
	}


	public Author getAuthor() {
		return author;
	}


	public void setAuthor(Author author) {
		this.author = author;
	}


	public Book(int bookID, String bookName, Author author) {
		super();
		this.bookID = bookID;
		this.bookName = bookName;
		this.author = author;
	}


	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return "Book [bookID=" + bookID + ", bookName=" + bookName + "]";
	}
	
	

	
	
	
	

}
