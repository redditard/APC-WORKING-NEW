package com.vibecoding.tourism.core.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

import com.vibecoding.tourism.core.dto.TourRequest;
import com.vibecoding.tourism.core.integration.ItinerarySummary;
import com.vibecoding.tourism.core.model.Tour;
import com.vibecoding.tourism.core.service.ItineraryGatewayService;
import com.vibecoding.tourism.core.service.TourService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/tours")
@Validated
public class TourController {

	private final TourService tourService;
	private final ItineraryGatewayService itineraryGatewayService;

	public TourController(TourService tourService, ItineraryGatewayService itineraryGatewayService) {
		this.tourService = tourService;
		this.itineraryGatewayService = itineraryGatewayService;
	}

	@GetMapping
	public ResponseEntity<List<Tour>> getAllTours() {
		return ResponseEntity.ok(tourService.getAllTours());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tour> getTour(@PathVariable @NotBlank String id) {
		return ResponseEntity.ok(tourService.getTourById(id));
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Tour> createTour(@Valid @RequestBody TourRequest request) {
		Tour created = tourService.createTour(request);
		return ResponseEntity.created(URI.create("/api/tours/" + created.getId())).body(created);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Tour> updateTour(@PathVariable @NotBlank String id, @Valid @RequestBody TourRequest request) {
		return ResponseEntity.ok(tourService.updateTour(id, request));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteTour(@PathVariable @NotBlank String id) {
		tourService.deleteTour(id);
		return ResponseEntity.noContent().build();
	}

	@PostMapping("/{id}/publish")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Tour> publishTour(@PathVariable @NotBlank String id,
			@RequestParam(name = "value", defaultValue = "true") boolean value) {
		return ResponseEntity.ok(tourService.setPublishedState(id, value));
	}

	@GetMapping("/{id}/itineraries")
	public ResponseEntity<List<ItinerarySummary>> getItinerariesForTour(@PathVariable @NotBlank String id) {
		return ResponseEntity.ok(itineraryGatewayService.listItinerariesForTour(id));
	}
}
