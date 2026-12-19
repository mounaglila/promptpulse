package com.novastack.promptpulse.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotBlank;

public record UsageRequest(
    @NotNull Long engineerId,
    @NotNull Long modelId,
    @NotNull @PositiveOrZero Long inputTokens,
    @NotNull @PositiveOrZero Long outputTokens,
    @NotBlank String purpose
) {}