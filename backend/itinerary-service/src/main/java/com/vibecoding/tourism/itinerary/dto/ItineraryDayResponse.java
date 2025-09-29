package com.vibecoding.tourism.itinerary.dto;

import java.util.List;

public record ItineraryDayResponse(
        Integer dayNumber,
        String title,
        String summary,
        List<ItineraryActivityResponse> activities) {
}
