package com.example.demo.rrpository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;

public interface UserRepository
extends JpaRepository<User, Long> {
}