package com.vibecoding.tourism.itinerary.dto;

import jakarta.validation.constraints.NotBlank;

public record ItineraryActivityRequest(
        @NotBlank(message = "Activity time is required") String time,
        @NotBlank(message = "Activity title is required") String title,
        String description,
        String location) {
}
