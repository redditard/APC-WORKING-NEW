package com.vibecoding.tourism.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.vibecoding.tourism.core.integration.ItineraryClient;
import com.vibecoding.tourism.core.integration.ItinerarySummary;
import com.vibecoding.tourism.core.service.exception.CoreServiceException;

import feign.FeignException;
import feign.Request;
import feign.Response;
import feign.RequestTemplate;

@ExtendWith(MockitoExtension.class)
class ItineraryGatewayServiceTest {

    @Mock
    private ItineraryClient itineraryClient;

    @InjectMocks
    private ItineraryGatewayService itineraryGatewayService;

    @Test
    void listItineraries_returnsClientResponse() {
        var summary = new ItinerarySummary("it-1", "tour-1", "Day Trip", "Explore the city", 1,
                List.of("city", "culture"), Instant.now());
        doReturn(List.of(summary)).when(itineraryClient).listByTour("tour-1");

        var results = itineraryGatewayService.listItinerariesForTour("tour-1");

        assertThat(results).hasSize(1);
        assertThat(results.getFirst().id()).isEqualTo("it-1");
    }

    @Test
    void listItineraries_whenNotFound_returnsEmptyList() {
        doThrow(FeignException.NotFound.class).when(itineraryClient).listByTour(anyString());
        var results = itineraryGatewayService.listItinerariesForTour("tour-1");
        assertThat(results).isEmpty();
    }

    @Test
    void listItineraries_whenOtherError_throwsCoreServiceException() {
        Request request = Request.create(Request.HttpMethod.GET, "/api/itineraries", Collections.emptyMap(),
                null, StandardCharsets.UTF_8, new RequestTemplate());
        Response response = Response.builder()
                .status(500)
                .reason("Server Error")
                .request(request)
                .build();

        doThrow(FeignException.errorStatus("itinerary-service", response)).when(itineraryClient).listByTour("tour-1");
        assertThrows(CoreServiceException.class, () -> itineraryGatewayService.listItinerariesForTour("tour-1"));
    }
}
