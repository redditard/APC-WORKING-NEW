package com.vibecoding.tourism.itinerary.dto;

import java.time.Instant;
import java.util.List;

public record ItineraryResponse(
        String id,
        String tourId,
        String title,
        String summary,
        Integer durationDays,
        List<String> tags,
        List<ItineraryDayResponse> days,
        Instant createdAt,
        Instant updatedAt) {
}
