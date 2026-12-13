package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.AadhaarDetails;
import com.example.demo.repository.AadhaarRepository;

@Service
public class AadhaarService {

    private final AadhaarRepository repository;

    public AadhaarService(AadhaarRepository repository) {
        this.repository = repository;
    }

    public AadhaarDetails save(AadhaarDetails details) {
        return repository.save(details);
    }

    public List<AadhaarDetails> getAll() {
        return repository.findAll();
    }

    public AadhaarDetails getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Aadhaar record not found: " + id));
    }

    public AadhaarDetails getByUserId(Long userId) {
        return repository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Aadhaar record not found for user: "
                                        + userId));
    }

    public AadhaarDetails update(
            Long id, AadhaarDetails updated) {

        AadhaarDetails existing = getById(id);

        existing.setUserId(updated.getUserId());
        existing.setMaskedAadhaar(updated.getMaskedAadhaar());
        existing.setVerificationStatus("NOT_VERIFIED");

        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Aadhaar record not found");
        }

        repository.deleteById(id);
    }
}