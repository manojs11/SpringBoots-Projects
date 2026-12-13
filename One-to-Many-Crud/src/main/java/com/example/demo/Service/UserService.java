package com.example.demo.Service;

import java.util.List;



import org.springframework.stereotype.Service;

import com.example.demo.Model.Product;
import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;

@Service
public class UserService {

	private UserRepository repository;
	
	public UserService(UserRepository repository) {
		this.repository=repository;
	}
	
	//Post
	public User saveUser(User user) {
		if(user.getProducts()!=null) {
			for (Product product:user.getProducts()) {
				product.setUser(user);
			}
		}
		return repository.save(user);
	}
	
	//Get all
	public List<User>getAllUser(){
		return repository.findAll();
	}
	
	//Get BY Id
	public User getUserById(Long id) {
		return repository.findById(id)
				.orElseThrow(()->
								new RuntimeException("User not Found with Id:" + id));
	}
	
	//Update
	public User updateUser(Long id,User user) {
		User existingUser=repository.findById(id)
				.orElseThrow(()->
				new RuntimeException("User not Found with Id:" + id));
		existingUser.setName(user.getName());
		
		if(user.getProducts()!=null) {
			for (Product product:user.getProducts()) {
				product.setUser(user);
			}
		}
		return repository.save(existingUser);
	}
	
	//Delete
	public void deleteUser(Long id) {
		User existingUser=repository.findById(id)
				.orElseThrow(()->
				new RuntimeException("User not Found with Id:" + id));
		
		repository.delete(existingUser);
	}
}
