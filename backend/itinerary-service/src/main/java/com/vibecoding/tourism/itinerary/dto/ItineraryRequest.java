package com.vibecoding.tourism.itinerary.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ItineraryRequest(
        @NotBlank(message = "tourId is required") String tourId,
        @NotBlank(message = "Title is required") @Size(max = 120, message = "Title can be at most 120 characters") String title,
        String summary,
        @NotNull(message = "Duration is required") Integer durationDays,
        List<String> tags,
        @Valid List<ItineraryDayRequest> days) {
}
