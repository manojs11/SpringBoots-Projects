package com.example.demo.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	private final UserRepository Repository;
	
	public UserServiceImpl(UserRepository Repository) {
		this.Repository= Repository;
	}
	
	//Save
	@Override
	public User saveUser(User user) {
		
		return Repository.save(user);
	}
	
	//Get
	@Override
	public List<User> getAllUsers() {
		return Repository.findAll();
	}
	
	//GetbyId
	@Override
	public User getUserById(Long id) {
		 return Repository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("User not found with id: " + id)
	                );
	}

	//Update
	@Override
	public User updateUser(Long id, User user) {
		 User existingUser = Repository.findById(id)
	                .orElseThrow(() ->
	                    new RuntimeException("User not found with id: " + id)
	                );

	        existingUser.setName(user.getName());
	        existingUser.setEmail(user.getEmail());
	        existingUser.setAddress(user.getAddress());

	        return Repository.save(existingUser);
	}
	
	//Delete
	@Override
	public void deleteUser(Long id) {
		User existingUser = Repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("User not found with id: " + id)
                );

        Repository.delete(existingUser);
		
	}

}
