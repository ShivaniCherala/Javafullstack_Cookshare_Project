package com.shivaniyoutube.taskproject.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shivaniyoutube.taskproject.model.User;
import com.shivaniyoutube.taskproject.service.user.IUserService;
import com.shivaniyoutube.taskproject.service.user.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
	
	private final IUserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<User> registerUser(@RequestBody User user) {
		
		User theUser = userService.registerUser(user);
		return ResponseEntity.ok(theUser);
	}
	
	@GetMapping
	public ResponseEntity<String> findUserByUsername(@RequestParam String username){
		String theUser = userService.findByUsername(username);
		return ResponseEntity.ok(theUser);
		
	}
	

}
