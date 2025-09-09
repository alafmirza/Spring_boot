package com.restAPI.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.restAPI.entity.Book;
import com.restAPI.service.bookService;

@RestController
public class Controller {
	
	@Autowired
	bookService bookservice;
	
	
	
	
	
	
	
	// get API
	
	
	@GetMapping("book")
	
	public ResponseEntity<List<Book>> getbooks(){    
		
		
		List<Book> list = this.bookservice.getBooks();	
		
		if(list.size()<=0) {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		
	     return ResponseEntity.status(HttpStatus.ACCEPTED).body(list);
	     
	     
}

	
	
	
	
	
	
	
	@GetMapping("/book/{id}")
    public ResponseEntity<Optional<Book>> getbook(@PathVariable("id") int id) {
		

		
      Optional<Book> b1 = this.bookservice.getBook(id);
      if(b1==null) {
    	 return  ResponseEntity.status(HttpStatus.NO_CONTENT).build();
      }
    	  
    	  
    	   return ResponseEntity.status(HttpStatus.ACCEPTED).body(b1);
      
		
    	
    }
	
	
	
	
	
	
	
	
	
	
	
	
	
	// create API
	
	@PostMapping("book")
	public ResponseEntity<Book> addbook(@RequestBody  Book book) {
		
	
		
		try {
			this.bookservice.addBook(book);
			return ResponseEntity.status(HttpStatus.CREATED).build();
			
		}catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	// delete API
	
	@DeleteMapping("book/{id}")
	public ResponseEntity<Void> deletebook(@PathVariable("id") int dID) {
		try {
		this.bookservice.deleteBook(dID);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}catch (Exception e) {
		e.printStackTrace();
		return ResponseEntity.status(HttpStatus.BAD_GATEWAY).build();
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//update API
	
	@PutMapping("book/{id}")
	public ResponseEntity<Book> updatebook(@RequestBody Book b,@PathVariable("id") int uID) {
		
	
	
	try{
		this.bookservice.updateBook(b,uID);
		return ResponseEntity.of(Optional.of(b));
	}catch (Exception e) {
		e.printStackTrace();
		return ResponseEntity.status(HttpStatus.NOT_EXTENDED).build();
	}
		
	
	
	}
	
	
	
	
	
	
	
	
	
	














}