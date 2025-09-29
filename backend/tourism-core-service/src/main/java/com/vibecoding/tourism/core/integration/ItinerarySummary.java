package com.vibecoding.tourism.core.integration;

import java.time.Instant;
import java.util.List;

public record ItinerarySummary(
        String id,
        String tourId,
        String title,
        String summary,
        Integer durationDays,
        List<String> tags,
        Instant updatedAt) {
}
