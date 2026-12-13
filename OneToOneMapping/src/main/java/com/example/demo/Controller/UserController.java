package com.example.demo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.User;
import com.example.demo.ServiceInterface.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	final UserService service;

	UserController(UserService service) {
		this.service = service;
	}
	@PostMapping
	public ResponseEntity<User>saveUser(@RequestBody User user){
		
		User obj = service.saveUser(user);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(obj);
		
	}

}
