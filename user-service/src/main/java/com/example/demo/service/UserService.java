package com.example.demo.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.demo.model.User;

@Service
public class UserService {

	private final Map<Long, User> users = Map.of(
			1L, new User(1L, "Manoj", "manoj@gmail.com"), 
			2L, new User(2L, "Kumar", "kumar@gmail.com"),
			3L, new User(3L, "Ravi", "ravi@gmail.com"));

	public User getUserById(Long id) {
		return users.get(id);
	}
}