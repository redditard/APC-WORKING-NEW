package com.vibecoding.tourism.core.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TourRequest(
        @NotBlank(message = "Tour code is required") String code,
        @NotBlank(message = "Tour name is required") @Size(max = 120, message = "Tour name must be under 120 characters") String name,
        @NotBlank(message = "Destination is required") String destination,
        @NotBlank(message = "Summary is required") @Size(max = 280, message = "Summary must be under 280 characters") String summary,
        String description,
        @NotNull(message = "Duration is required") Integer durationDays,
        List<String> highlights,
        List<String> images,
        @NotNull(message = "Base price is required") @DecimalMin(value = "0.0", inclusive = false, message = "Base price must be greater than zero") BigDecimal basePrice,
        boolean published,
        LocalDate availableFrom,
        LocalDate availableTo) {
}
