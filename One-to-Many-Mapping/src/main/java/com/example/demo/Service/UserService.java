package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;

@Service
public class UserService {

	private final UserRepository repository;

	public UserService(UserRepository repository) {
		this.repository = repository;
	}

	public User saveUser(User user) {

		if (user.getProducts() != null) {
			for (Product product : user.getProducts()) {
				product.setUser(user);
			}
		}

		return repository.save(user);
	}

}
