package com.novastack.promptpulse.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novastack.promptpulse.dto.*;
import com.novastack.promptpulse.model.*;
import com.novastack.promptpulse.repository.*;

@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository modelRepository;
    private final UsageLogRepository usageRepository;

    public UsageService(
        EngineerRepository engineerRepository,
        LlmModelRepository modelRepository,
        UsageLogRepository usageRepository
    ) {
        this.engineerRepository = engineerRepository;
        this.modelRepository = modelRepository;
        this.usageRepository = usageRepository;
    }

    public List<UsageResponse> getAllUsages() {
        return usageRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional
    public UsageResponse recordUsage(UsageRequest request) {

        Engineer engineer = engineerRepository.findById(request.engineerId())
            .orElseThrow(() -> new IllegalArgumentException("Engineer not found"));

        LlmModel model = modelRepository.findById(request.modelId())
            .orElseThrow(() -> new IllegalArgumentException("Model not found"));

        if (!engineer.isActive()) {
            throw new IllegalArgumentException("Engineer is inactive");
        }

        if (!model.isActive()) {
            throw new IllegalArgumentException("Model is inactive");
        }

        if (request.inputTokens() < 0 || request.outputTokens() < 0) {
            throw new IllegalArgumentException("Token counts cannot be negative");
        }

        UsageLog log = new UsageLog();
        log.setEngineer(engineer);
        log.setModel(model);
        log.setInputTokens(request.inputTokens());
        log.setOutputTokens(request.outputTokens());
        log.setPurpose(request.purpose());
        log.setUsedAt(LocalDateTime.now());

        return toResponse(usageRepository.save(log));
    }

    public QuotaResponse getQuota(Long engineerId) {

        Engineer engineer = engineerRepository.findById(engineerId)
            .orElseThrow(() -> new IllegalArgumentException("Engineer not found"));

        LocalDateTime start = LocalDate.now()
            .withDayOfMonth(1).atStartOfDay();

        LocalDateTime end = LocalDate.now()
            .withDayOfMonth(1).plusMonths(1).atStartOfDay();

        Long consumed = usageRepository.calculateMonthlyTokens(
            engineerId, start, end
        );

        if (consumed == null) consumed = 0L;

        Long limit = engineer.getMonthlyTokenLimit();
        if (limit == null || limit <= 0) {
            throw new IllegalStateException("Engineer monthly limit is not configured");
        }

        long remaining = Math.max(0, limit - consumed);
        double percentage = consumed * 100.0 / limit;

        String status;
        if (percentage >= 100) {
            status = "Quota reached";
        } else if (percentage >= 80) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return new QuotaResponse(
            engineer.getId(),
            engineer.getFullName(),
            consumed,
            limit,
            remaining,
            Math.round(percentage * 100.0) / 100.0,
            status
        );
    }

    private UsageResponse toResponse(UsageLog log) {
        return new UsageResponse(
            log.getId(),
            log.getEngineer().getId(),
            log.getEngineer().getFullName(),
            log.getModel().getId(),
            log.getModel().getProvider(),
            log.getModel().getModelName(),
            log.getInputTokens(),
            log.getOutputTokens(),
            log.getPurpose(),
            log.getUsedAt()
        );
    }
}