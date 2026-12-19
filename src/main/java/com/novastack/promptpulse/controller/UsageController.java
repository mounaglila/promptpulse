package com.novastack.promptpulse.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.novastack.promptpulse.dto.*;
import com.novastack.promptpulse.service.UsageService;

@RestController
@RequestMapping("/api")
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping("/usages")
    public List<UsageResponse> getUsages() {
        return usageService.getAllUsages();
    }

    @PostMapping("/usages")
    @ResponseStatus(HttpStatus.CREATED)
    public UsageResponse recordUsage(@Valid @RequestBody UsageRequest request) {
        return usageService.recordUsage(request);
    }

    @GetMapping("/engineers/{id}/quota")
    public QuotaResponse getQuota(@PathVariable Long id) {
        return usageService.getQuota(id);
    }
}