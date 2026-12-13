package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.VoterDetails;
import com.example.demo.repository.VoterRepository;

@Service
public class VoterService {

    private final VoterRepository repository;

    public VoterService(VoterRepository repository) {
        this.repository = repository;
    }

    public VoterDetails save(VoterDetails details) {
        return repository.save(details);
    }

    public List<VoterDetails> getAll() {
        return repository.findAll();
    }

    public VoterDetails getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Voter record not found: " + id));
    }

    public VoterDetails getByUserId(Long userId) {
        return repository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Voter record not found for user: "
                                        + userId));
    }

    public VoterDetails update(
            Long id, VoterDetails updated) {

        VoterDetails existing = getById(id);

        existing.setUserId(updated.getUserId());
        existing.setMaskedVoterId(updated.getMaskedVoterId());
        existing.setVerificationStatus("NOT_VERIFIED");

        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Voter record not found");
        }

        repository.deleteById(id);
    }
}