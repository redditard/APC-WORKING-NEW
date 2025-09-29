package com.vibecoding.tourism.itinerary.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.vibecoding.tourism.itinerary.dto.ItineraryActivityRequest;
import com.vibecoding.tourism.itinerary.dto.ItineraryDayRequest;
import com.vibecoding.tourism.itinerary.dto.ItineraryRequest;
import com.vibecoding.tourism.itinerary.model.Itinerary;
import com.vibecoding.tourism.itinerary.repository.ItineraryRepository;

@ExtendWith(MockitoExtension.class)
class ItineraryServiceTest {

    @Mock
    private ItineraryRepository repository;

    @InjectMocks
    private ItineraryService service;

    @Test
    void createItinerary_persistsAndReturnsResponse() {
        var request = new ItineraryRequest(
                "tour-123",
                "Desert Adventure",
                "An unforgettable journey",
                5,
                List.of("adventure", "desert"),
                List.of(new ItineraryDayRequest(
                        1,
                        "Arrival",
                        "Check in and relax",
                        List.of(new ItineraryActivityRequest(
                                "15:00",
                                "Check-in",
                                "Hotel check-in",
                                "Sahara Lodge")))));

        doAnswer(invocation -> {
            Itinerary itinerary = invocation.getArgument(0);
            itinerary.setId("it-1");
            itinerary.setCreatedAt(Instant.now());
            itinerary.setUpdatedAt(Instant.now());
            return itinerary;
        }).when(repository).save(any(Itinerary.class));

        var response = service.createItinerary(request);

        verify(repository).save(any(Itinerary.class));
        assertThat(response.id()).isEqualTo("it-1");
        assertThat(response.tourId()).isEqualTo("tour-123");
        assertThat(response.days()).hasSize(1);
    }

    @Test
    void updateItinerary_whenMissing_throwsException() {
    doAnswer(invocation -> Optional.empty()).when(repository).findById("missing");

        assertThrows(ItineraryServiceException.class,
                () -> service.updateItinerary("missing", new ItineraryRequest(
                        "tour",
                        "Title",
                        null,
                        3,
                        null,
                        null)));
    }
}
