package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.VoterDetails;

public interface VoterRepository
extends JpaRepository<VoterDetails, Long> {

Optional<VoterDetails> findByUserId(Long userId);
}
