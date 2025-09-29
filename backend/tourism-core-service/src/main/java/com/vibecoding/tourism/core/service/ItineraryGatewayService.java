package com.vibecoding.tourism.core.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vibecoding.tourism.core.integration.ItineraryClient;
import com.vibecoding.tourism.core.integration.ItinerarySummary;
import com.vibecoding.tourism.core.service.exception.CoreServiceException;

import feign.FeignException;

@Service
@Transactional(readOnly = true)
public class ItineraryGatewayService {

    private final ItineraryClient itineraryClient;

    public ItineraryGatewayService(ItineraryClient itineraryClient) {
        this.itineraryClient = itineraryClient;
    }

    public List<ItinerarySummary> listItinerariesForTour(String tourId) {
        try {
            return itineraryClient.listByTour(tourId);
        } catch (FeignException.NotFound ex) {
            return Collections.emptyList();
        } catch (FeignException ex) {
            throw new CoreServiceException("Failed to fetch itineraries from itinerary-service", ex);
        }
    }

    public ItinerarySummary getItinerary(String itineraryId) {
        try {
            return itineraryClient.getById(itineraryId);
        } catch (FeignException.NotFound ex) {
            throw new CoreServiceException("Itinerary not found: " + itineraryId, ex);
        } catch (FeignException ex) {
            throw new CoreServiceException("Failed to fetch itinerary from itinerary-service", ex);
        }
    }
}
