package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.PanDetails;

public interface PanRepository
extends JpaRepository<PanDetails, Long> {

Optional<PanDetails> findByUserId(Long userId);
}