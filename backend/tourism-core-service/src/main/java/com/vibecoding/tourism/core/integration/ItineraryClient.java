package com.vibecoding.tourism.core.integration;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "itinerary-service", url = "${services.itinerary.base-url}", path = "/api/itineraries")
public interface ItineraryClient {

    @GetMapping
    List<ItinerarySummary> listByTour(@RequestParam("tourId") String tourId);

    @GetMapping("/{id}")
    ItinerarySummary getById(@PathVariable("id") String id);
}
