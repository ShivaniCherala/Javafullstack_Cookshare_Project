package com.shivaniyoutube.taskproject.service.user;

import org.springframework.stereotype.Service;

import com.shivaniyoutube.taskproject.model.User;
import com.shivaniyoutube.taskproject.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
	
	private final UserRepository userRepository;

	@Override
	public User registerUser(User user) {
		// TODO Auto-generated method stub
		return userRepository.save(user);
	}

	@Override
	public String findByUsername(String username) {
		// TODO Auto-generated method stub
		User user = userRepository.findByUsername(username);
		if(user != null) {
			return user.getUsername();
			}
		return null;
	}

}
