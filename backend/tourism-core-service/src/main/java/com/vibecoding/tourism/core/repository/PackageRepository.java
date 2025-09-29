package com.vibecoding.tourism.core.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.vibecoding.tourism.core.model.Package;

public interface PackageRepository extends MongoRepository<Package, String> {

    List<Package> findByTourId(String tourId);

    List<Package> findByTourIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            String tourId,
            LocalDate startDate,
            LocalDate endDate);
}
