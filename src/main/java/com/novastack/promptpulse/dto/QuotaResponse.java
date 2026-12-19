package com.novastack.promptpulse.dto;

public record QuotaResponse(
    Long engineerId,
    String engineerName,
    Long consumedTokens,
    Long monthlyTokenLimit,
    Long remainingTokens,
    double usagePercentage,
    String status
) {}