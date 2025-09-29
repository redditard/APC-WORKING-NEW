package com.vibecoding.tourism.itinerary.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.vibecoding.tourism.itinerary.model.Itinerary;

public interface ItineraryRepository extends MongoRepository<Itinerary, String> {

    List<Itinerary> findByTourId(String tourId);
}
