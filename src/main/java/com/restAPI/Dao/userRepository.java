package com.restAPI.Dao;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restAPI.entity.Book;

@Repository
public interface userRepository extends JpaRepository<Book, Integer> {
	

}
