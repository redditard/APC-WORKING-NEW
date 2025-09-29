package com.vibecoding.tourism.core.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PackageRequest(
        @NotBlank(message = "tourId is required") String tourId,
        @NotBlank(message = "Package name is required") String name,
        String description,
        @NotNull(message = "Price per person is required") @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero") BigDecimal pricePerPerson,
        @NotNull(message = "Capacity is required") @Min(value = 1, message = "Capacity must be at least 1") Integer capacity,
        Integer availableSlots,
        @NotNull(message = "Start date is required") LocalDate startDate,
        @NotNull(message = "End date is required") LocalDate endDate,
        boolean active) {
}
