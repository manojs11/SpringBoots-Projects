package com.example.demo.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.VoterDetails;
import com.example.demo.repository.VoterRepository;
import com.example.demo.service.VoterService;

@RestController
@RequestMapping("/api/voter")
public class VoterController {

    private final VoterRepository repository;

    public VoterController(VoterRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/user/{userId}")
    public VoterDetails getByUserId(
            @PathVariable Long userId) {

        return repository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Voter details not found"));
    }
}