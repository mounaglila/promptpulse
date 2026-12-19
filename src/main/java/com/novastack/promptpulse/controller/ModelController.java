package com.novastack.promptpulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.repository.LlmModelRepository;

@RestController
@RequestMapping("/api/models")
public class ModelController {

    private final LlmModelRepository repository;

    public ModelController(LlmModelRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<ModelResponse> getAll() {
        return repository.findAll().stream()
            .map(m -> new ModelResponse(
                m.getId(), m.getProvider(), m.getModelName(), m.isActive()
            ))
            .toList();
    }
}