package com.vibecoding.tourism.itinerary.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vibecoding.tourism.itinerary.dto.ItineraryRequest;
import com.vibecoding.tourism.itinerary.dto.ItineraryResponse;
import com.vibecoding.tourism.itinerary.dto.ItinerarySummaryResponse;
import com.vibecoding.tourism.itinerary.service.ItineraryService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/itineraries")
@Validated
public class ItineraryController {

    private final ItineraryService itineraryService;

    public ItineraryController(ItineraryService itineraryService) {
        this.itineraryService = itineraryService;
    }

    @PostMapping
    public ResponseEntity<ItineraryResponse> create(@Valid @RequestBody ItineraryRequest request) {
        var created = itineraryService.createItinerary(request);
        return ResponseEntity.created(URI.create("/api/itineraries/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItineraryResponse> update(
            @PathVariable @NotBlank String id,
            @Valid @RequestBody ItineraryRequest request) {
        return ResponseEntity.ok(itineraryService.updateItinerary(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItineraryResponse> get(@PathVariable @NotBlank String id) {
        return ResponseEntity.ok(itineraryService.getItinerary(id));
    }

    @GetMapping
    public ResponseEntity<List<ItinerarySummaryResponse>> list(
            @RequestParam(name = "tourId", required = false) String tourId) {
        if (tourId != null && !tourId.isBlank()) {
            return ResponseEntity.ok(itineraryService.listByTour(tourId));
        }
        return ResponseEntity.ok(itineraryService.listAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable @NotBlank String id) {
        itineraryService.deleteItinerary(id);
        return ResponseEntity.noContent().build();
    }
}
