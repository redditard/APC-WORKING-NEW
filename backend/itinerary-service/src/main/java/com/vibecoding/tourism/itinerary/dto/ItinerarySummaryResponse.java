package com.vibecoding.tourism.itinerary.dto;

import java.time.Instant;
import java.util.List;

public record ItinerarySummaryResponse(
        String id,
        String tourId,
        String title,
        String summary,
        Integer durationDays,
        List<String> tags,
        Instant updatedAt) {
}
