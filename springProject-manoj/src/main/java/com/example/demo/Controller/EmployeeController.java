package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;

@RestController
@RequestMapping("/api")
public class EmployeeController {
	@GetMapping("/get")
	public String getuser() {
		return "This for the simple get request...";
	}
	
	
	List<User> users= new ArrayList<>();
	
	public EmployeeController(){
		users.add(new User(1,"Manoj","manoj@gmail.com"));
		users.add(new User(2, "Arun", "arun@gmail.com"));
        users.add(new User(3, "Kumar", "kumar@gmail.com"));
	}
	
	@GetMapping("/user")
	public List<User> getUser(){
		return users;
	}
	
	
	@GetMapping("/user/{id}")
    public User getUserById(@PathVariable int id) {

        for (User user : users) {

            if (user.getId() == id) {
                return user;
            }
        }

        return null;
    }
	
//	@GetMapping("/user")
//	public User getUser1() {
//		
//		return new User(
//				1,
//				"Manoj",
//				"manoj@email.com");	
//	}
}
