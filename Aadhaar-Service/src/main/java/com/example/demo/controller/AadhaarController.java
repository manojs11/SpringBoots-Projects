package com.example.demo.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import com.example.demo.entity.AadhaarDetails;
import com.example.demo.repository.AadhaarRepository;
import com.example.demo.service.AadhaarService;
@RestController
@RequestMapping("/api/aadhaar")
public class AadhaarController {

    private final AadhaarRepository repository;

    public AadhaarController(AadhaarRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/user/{userId}")
    public AadhaarDetails getByUserId(
            @PathVariable Long userId) {

        return repository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Aadhaar details not found"));
    }
}