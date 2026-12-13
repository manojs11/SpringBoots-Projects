package com.example.demo;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final InMemoryUserDetailsManager userDetailsManager;

    public AuthController(InMemoryUserDetailsManager userDetailsManager) {
        this.userDetailsManager = userDetailsManager;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        UserDetails user = User
                .withUsername(request.getUsername())
                .password("{noop}" + request.getPassword())
                .roles("USER")
                .build();

        userDetailsManager.createUser(user);

        return "User registered successfully";
    }
}