package com.example.demo.ServiceImpl;

import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.ServiceInterface.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository Repository;

	public UserServiceImpl(UserRepository Repository) {
		this.Repository = Repository;
	}

	@Override
	public User saveUser(User user) {
		return Repository.save(user);
	}

}
