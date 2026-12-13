package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.AadhaarDetails;

public interface AadhaarRepository
extends JpaRepository<AadhaarDetails, Long> {

Optional<AadhaarDetails> findByUserId(Long userId);
}