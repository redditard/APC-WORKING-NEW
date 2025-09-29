package com.vibecoding.tourism.core.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookingRequest(
        @NotBlank(message = "User ID is required") String userId,
        @NotBlank(message = "Tour ID is required") String tourId,
        @NotBlank(message = "Package ID is required") String packageId,
        @NotNull(message = "Travel date is required") @FutureOrPresent(message = "Travel date cannot be in the past") LocalDate travelDate,
        @NotNull(message = "Number of travelers is required") @Min(value = 1, message = "At least one traveler is required") Integer travelers,
        String notes) {
}
