package com.vibecoding.tourism.core.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.vibecoding.tourism.core.model.Tour;

public interface TourRepository extends MongoRepository<Tour, String> {

    Optional<Tour> findByCode(String code);
}
