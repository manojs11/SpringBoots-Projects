package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.PanDetails;
import com.example.demo.repository.PanRepository;

@Service
public class PanService {

    private final PanRepository repository;

    public PanService(PanRepository repository) {
        this.repository = repository;
    }

    public PanDetails save(PanDetails details) {
        return repository.save(details);
    }

    public List<PanDetails> getAll() {
        return repository.findAll();
    }

    public PanDetails getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "PAN record not found: " + id));
    }

    public PanDetails getByUserId(Long userId) {
        return repository.findByUserId(userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "PAN record not found for user: "
                                        + userId));
    }

    public PanDetails update(Long id, PanDetails updated) {
        PanDetails existing = getById(id);

        existing.setUserId(updated.getUserId());
        existing.setMaskedPan(updated.getMaskedPan());
        existing.setVerificationStatus("NOT_VERIFIED");

        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("PAN record not found");
        }

        repository.deleteById(id);
    }
}