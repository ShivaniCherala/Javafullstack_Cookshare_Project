package com.shivaniyoutube.taskproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivaniyoutube.taskproject.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	User findByUsername(String username);

}
