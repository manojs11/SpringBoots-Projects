package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.UserFullDetailsResponse;
import com.example.demo.entity.User;
import com.example.demo.rrpository.UserRepository;

@Service
public class UserCommunicationService {

    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    public UserCommunicationService(
            UserRepository userRepository,
            RestTemplate restTemplate) {

        this.userRepository = userRepository;
        this.restTemplate = restTemplate;
    }

    public UserFullDetailsResponse getFullDetails(Long userId) {

        // 1. Get user from User Service database
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 2. Connect to Aadhaar Service
        Object aadhaar = restTemplate.getForObject(
                "http://localhost:8082/api/aadhaar/user/" + userId,
                Object.class
        );

        // 3. Connect to PAN Service
        Object pan = restTemplate.getForObject(
                "http://localhost:8083/api/pan/user/" + userId,
                Object.class
        );

        // 4. Connect to Voter Service
        Object voter = restTemplate.getForObject(
                "http://localhost:8084/api/voter/user/" + userId,
                Object.class
        );

        // 5. Combine all responses
        return new UserFullDetailsResponse(
                user,
                aadhaar,
                pan,
                voter
        );
    }
}