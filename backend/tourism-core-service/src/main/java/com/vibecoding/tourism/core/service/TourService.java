package com.vibecoding.tourism.core.service;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vibecoding.tourism.core.dto.TourRequest;
import com.vibecoding.tourism.core.model.Tour;
import com.vibecoding.tourism.core.repository.TourRepository;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;
import com.vibecoding.tourism.core.service.exception.ResourceNotFoundException;

@Service
@Transactional
public class TourService {

    private final TourRepository tourRepository;

    public TourService(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    public Tour createTour(TourRequest request) {
        if (tourRepository.findByCode(request.code()).isPresent()) {
            throw new InvalidOperationException("Tour code already exists: " + request.code());
        }

        var now = Instant.now();
        var tour = new Tour();
        tour.setCode(request.code());
        tour.setName(request.name());
        tour.setDestination(request.destination());
        tour.setSummary(request.summary());
        tour.setDescription(request.description());
        tour.setDurationDays(request.durationDays());
        tour.setHighlights(request.highlights());
        tour.setImages(request.images());
        tour.setBasePrice(request.basePrice());
        tour.setPublished(request.published());
        tour.setAvailableFrom(request.availableFrom());
        tour.setAvailableTo(request.availableTo());
        tour.setCreatedAt(now);
        tour.setUpdatedAt(now);

        return tourRepository.save(tour);
    }

    public Tour updateTour(String id, TourRequest request) {
        var existing = getTourById(id);

        tourRepository.findByCode(request.code())
                .filter(tour -> !tour.getId().equals(id))
                .ifPresent(conflict -> {
                    throw new InvalidOperationException("Tour code already exists: " + request.code());
                });

        existing.setCode(request.code());
        existing.setName(request.name());
        existing.setDestination(request.destination());
        existing.setSummary(request.summary());
        existing.setDescription(request.description());
        existing.setDurationDays(request.durationDays());
        existing.setHighlights(request.highlights());
        existing.setImages(request.images());
        existing.setBasePrice(request.basePrice());
        existing.setPublished(request.published());
        existing.setAvailableFrom(request.availableFrom());
        existing.setAvailableTo(request.availableTo());
        existing.setUpdatedAt(Instant.now());

        return tourRepository.save(existing);
    }

    public void deleteTour(String id) {
        if (!tourRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tour not found: " + id);
        }
        tourRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Tour getTourById(String id) {
        return tourRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tour not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Tour> getAllTours() {
        return tourRepository.findAll();
    }

    public Tour setPublishedState(String id, boolean published) {
        var tour = getTourById(id);
        tour.setPublished(published);
        tour.setUpdatedAt(Instant.now());
        return tourRepository.save(tour);
    }
}
