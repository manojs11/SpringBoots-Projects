package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.PanDetails;
import com.example.demo.repository.PanRepository;

@RestController
@RequestMapping("/api/pan")
public class PanController {

    private final PanRepository repository;

    public PanController(PanRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/user/{userId}")
    public PanDetails getByUserId(
            @PathVariable Long userId) {

        return repository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "PAN details not found"));
    }
}