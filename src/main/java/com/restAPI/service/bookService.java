package com.restAPI.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.restAPI.Dao.userRepository;
import com.restAPI.entity.Book;

@Component
public class bookService {
	
	@Autowired
private	userRepository userrepository;

	
  
  
	public List<Book> getBooks(){
		
	return	this.userrepository.findAll();
		
	}
	
	
	public Optional<Book> getBook(int id) {
	
	Optional<Book> B1=null;
	try {
		 B1 = this.userrepository.findById(id);
		
	}catch (Exception e) {
	     e.printStackTrace();
	}

	return B1;
	
		 
	}
	
	
	
	
	
	public Book addBook(Book b) {
		try {
			
	return this.userrepository.save(b);
		 
		 
		}catch (Exception e) {
		e.printStackTrace();	
		}
		return b;
		
	}
	
	
	
	
	
	
	
	
	public void deleteBook(int did) {
		try {
	       
			this.userrepository.deleteById(did);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
		
	public Book updateBook(Book b,int uid) {
		 
		
		try {
		
			b.setBookID(uid);
		return	this.userrepository.save(b);
		
		}catch (Exception e) {
			e.printStackTrace();
		}

		return b;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}























