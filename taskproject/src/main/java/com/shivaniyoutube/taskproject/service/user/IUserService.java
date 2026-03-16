package com.shivaniyoutube.taskproject.service.user;

import com.shivaniyoutube.taskproject.model.User;

public interface IUserService {
	
	User registerUser(User user);
	
	String findByUsername(String username);

}
