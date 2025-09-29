package com.vibecoding.tourism.itinerary.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ItineraryDayRequest(
        @NotNull(message = "Day number is required")
        @Min(value = 1, message = "Day number must be at least 1")
        @Max(value = 60, message = "Day number cannot exceed 60")
        Integer dayNumber,
        @NotBlank(message = "Day title is required") String title,
        String summary,
        @Valid List<ItineraryActivityRequest> activities) {
}
