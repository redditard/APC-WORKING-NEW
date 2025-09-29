package com.vibecoding.tourism.itinerary.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vibecoding.tourism.itinerary.dto.ItineraryActivityRequest;
import com.vibecoding.tourism.itinerary.dto.ItineraryActivityResponse;
import com.vibecoding.tourism.itinerary.dto.ItineraryDayRequest;
import com.vibecoding.tourism.itinerary.dto.ItineraryDayResponse;
import com.vibecoding.tourism.itinerary.dto.ItineraryRequest;
import com.vibecoding.tourism.itinerary.dto.ItineraryResponse;
import com.vibecoding.tourism.itinerary.dto.ItinerarySummaryResponse;
import com.vibecoding.tourism.itinerary.model.Itinerary;
import com.vibecoding.tourism.itinerary.model.ItineraryActivity;
import com.vibecoding.tourism.itinerary.model.ItineraryDay;
import com.vibecoding.tourism.itinerary.repository.ItineraryRepository;

@Service
@Transactional
public class ItineraryService {

    private final ItineraryRepository repository;

    public ItineraryService(ItineraryRepository repository) {
        this.repository = repository;
    }

    public ItineraryResponse createItinerary(ItineraryRequest request) {
        var now = Instant.now();
        var itinerary = new Itinerary();
        itinerary.setTourId(request.tourId());
        itinerary.setTitle(request.title());
        itinerary.setSummary(request.summary());
        itinerary.setDurationDays(request.durationDays());
        itinerary.setTags(request.tags());
        itinerary.setDays(toDays(request.days()));
        itinerary.setCreatedAt(now);
        itinerary.setUpdatedAt(now);

        var saved = repository.save(itinerary);
        return toResponse(saved);
    }

    public ItineraryResponse updateItinerary(String id, ItineraryRequest request) {
        var itinerary = repository.findById(id)
                .orElseThrow(() -> new ItineraryServiceException("Itinerary not found: " + id));

        itinerary.setTourId(request.tourId());
        itinerary.setTitle(request.title());
        itinerary.setSummary(request.summary());
        itinerary.setDurationDays(request.durationDays());
        itinerary.setTags(request.tags());
        itinerary.setDays(toDays(request.days()));
        itinerary.setUpdatedAt(Instant.now());

        var saved = repository.save(itinerary);
        return toResponse(saved);
    }

    public void deleteItinerary(String id) {
        if (!repository.existsById(id)) {
            throw new ItineraryServiceException("Itinerary not found: " + id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public ItineraryResponse getItinerary(String id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ItineraryServiceException("Itinerary not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ItinerarySummaryResponse> listByTour(String tourId) {
        return repository.findByTourId(tourId).stream()
                .sorted(Comparator.comparing(Itinerary::getUpdatedAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .map(this::toSummary)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ItinerarySummaryResponse> listAll() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(Itinerary::getUpdatedAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .map(this::toSummary)
                .toList();
    }

    private List<ItineraryDay> toDays(List<ItineraryDayRequest> dayRequests) {
        if (dayRequests == null) {
            return new ArrayList<>();
        }
        return dayRequests.stream()
                .sorted(Comparator.comparing(ItineraryDayRequest::dayNumber))
                .map(day -> {
                    var itineraryDay = new ItineraryDay();
                    itineraryDay.setDayNumber(day.dayNumber());
                    itineraryDay.setTitle(day.title());
                    itineraryDay.setSummary(day.summary());
                    itineraryDay.setActivities(toActivities(day.activities()));
                    return itineraryDay;
                })
                .collect(Collectors.toList());
    }

    private List<ItineraryActivity> toActivities(List<ItineraryActivityRequest> activityRequests) {
        if (activityRequests == null) {
            return new ArrayList<>();
        }
        return activityRequests.stream()
                .map(activity -> {
                    var itineraryActivity = new ItineraryActivity();
                    itineraryActivity.setTime(activity.time());
                    itineraryActivity.setTitle(activity.title());
                    itineraryActivity.setDescription(activity.description());
                    itineraryActivity.setLocation(activity.location());
                    return itineraryActivity;
                })
                .collect(Collectors.toList());
    }

    private ItineraryResponse toResponse(Itinerary itinerary) {
        return new ItineraryResponse(
                itinerary.getId(),
                itinerary.getTourId(),
                itinerary.getTitle(),
                itinerary.getSummary(),
                itinerary.getDurationDays(),
                itinerary.getTags(),
                itinerary.getDays().stream()
                        .map(day -> new ItineraryDayResponse(
                                day.getDayNumber(),
                                day.getTitle(),
                                day.getSummary(),
                                day.getActivities().stream()
                                        .map(activity -> new ItineraryActivityResponse(
                                                activity.getTime(),
                                                activity.getTitle(),
                                                activity.getDescription(),
                                                activity.getLocation()))
                                        .toList()))
                        .toList(),
                itinerary.getCreatedAt(),
                itinerary.getUpdatedAt());
    }

    private ItinerarySummaryResponse toSummary(Itinerary itinerary) {
        return new ItinerarySummaryResponse(
                itinerary.getId(),
                itinerary.getTourId(),
                itinerary.getTitle(),
                itinerary.getSummary(),
                itinerary.getDurationDays(),
                itinerary.getTags(),
                itinerary.getUpdatedAt());
    }
}
