package com.vibecoding.tourism.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.vibecoding.tourism.core.dto.TourRequest;
import com.vibecoding.tourism.core.model.Tour;
import com.vibecoding.tourism.core.repository.TourRepository;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;
import com.vibecoding.tourism.core.service.exception.ResourceNotFoundException;

@ExtendWith(MockitoExtension.class)
class TourServiceTest {

    @Mock
    private TourRepository tourRepository;

    @InjectMocks
    private TourService tourService;

    @Test
    void createTour_persistsNewTour() {
        var request = new TourRequest(
                "TOUR-001",
                "Alpine Escape",
                "Switzerland",
                "A scenic mountain retreat",
                "Full description",
                7,
                List.of("Hiking", "Glacier walk"),
                List.of("img1.jpg"),
                BigDecimal.valueOf(2499.99),
                true,
                LocalDate.now(),
                LocalDate.now().plusMonths(6));

    doReturn(Optional.empty()).when(tourRepository).findByCode("TOUR-001");
    var savedTour = new Tour();
    savedTour.setId("id-123");
        doReturn(savedTour).when(tourRepository).save(any(Tour.class));

        var result = tourService.createTour(request);

        assertThat(result.getId()).isEqualTo("id-123");
        ArgumentCaptor<Tour> captor = ArgumentCaptor.forClass(Tour.class);
        verify(tourRepository).save(captor.capture());
        var persisted = captor.getValue();
        assertThat(persisted.getCode()).isEqualTo("TOUR-001");
        assertThat(persisted.getCreatedAt()).isNotNull();
        assertThat(persisted.getUpdatedAt()).isNotNull();
    }

    @Test
    void createTour_whenCodeExists_throwsException() {
        var request = new TourRequest(
                "TOUR-001",
                "Alpine Escape",
                "Switzerland",
                "A scenic mountain retreat",
                "Full description",
                7,
                List.of("Hiking"),
                List.of("img1.jpg"),
                BigDecimal.valueOf(2499.99),
                true,
                LocalDate.now(),
                LocalDate.now().plusMonths(6));

    var existing = new Tour();
    existing.setId("existing");
    doReturn(Optional.of(existing)).when(tourRepository).findByCode("TOUR-001");

        assertThrows(InvalidOperationException.class, () -> tourService.createTour(request));
    }

    @Test
    void updateTour_updatesFields() {
    var existing = new Tour();
    existing.setId("id-123");
    existing.setCode("TOUR-001");
    existing.setName("Old Name");
    existing.setUpdatedAt(Instant.now());
        doReturn(Optional.of(existing)).when(tourRepository).findById("id-123");
        doReturn(Optional.empty()).when(tourRepository).findByCode("TOUR-002");
        doReturn(existing).when(tourRepository).save(existing);

        var request = new TourRequest(
                "TOUR-002",
                "Updated Tour",
                "Switzerland",
                "Updated summary",
                "Updated description",
                10,
                List.of(),
                List.of(),
                BigDecimal.valueOf(1999.00),
                false,
                LocalDate.now(),
                LocalDate.now().plusMonths(3));

        var updated = tourService.updateTour("id-123", request);

        assertThat(updated.getCode()).isEqualTo("TOUR-002");
        assertThat(updated.getName()).isEqualTo("Updated Tour");
        assertThat(updated.getUpdatedAt()).isNotNull();
    }

    @Test
    void deleteTour_whenMissing_throws() {
        doReturn(false).when(tourRepository).existsById("missing");
        assertThrows(ResourceNotFoundException.class, () -> tourService.deleteTour("missing"));
    }

    @Test
    void publishState_updatesFlag() {
    var tour = new Tour();
    tour.setId("id-1");
    tour.setPublished(false);
    tour.setUpdatedAt(Instant.now());
        doReturn(Optional.of(tour)).when(tourRepository).findById("id-1");
        doReturn(tour).when(tourRepository).save(tour);

        var updated = tourService.setPublishedState("id-1", true);

        assertThat(updated.isPublished()).isTrue();
        verify(tourRepository).save(tour);
    }
}
