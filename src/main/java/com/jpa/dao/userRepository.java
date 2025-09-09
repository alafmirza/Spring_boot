package com.jpa.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpa.entity.User;

public interface userRepository extends JpaRepository<User, Integer> {

	public List<User> findByName(String name);
	
}
