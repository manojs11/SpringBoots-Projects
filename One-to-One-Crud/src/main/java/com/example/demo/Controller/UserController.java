package com.example.demo.Controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.Service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	private UserService service;
	
	public UserController(UserService service) {
		this.service=service;
	}
	@PostMapping("/post")
	public User saveUser(@RequestBody User user){
		
		return service.saveUser(user);
		
	}
	@GetMapping("/get")
	public List<User> getAllUsers(){
		return service.getAllUsers();
		
	}
	@GetMapping("/get/{id}")
	public User getUserById(@PathVariable Long id){
		return service.getUserById(id);
		
	}
	@PutMapping("/put/{id}")
	public User updateUser(
			@PathVariable Long id,
			@RequestBody User user
			){
				return service.updateUser(id, user);
		
	}
	@DeleteMapping("/delete/{id}")
	public String deleteUser(@PathVariable Long id) {
		service.deleteUser(id);
		return "The User deleted Successfully";
	}
	

}
