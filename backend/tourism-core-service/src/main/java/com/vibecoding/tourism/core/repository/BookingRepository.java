package com.vibecoding.tourism.core.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.vibecoding.tourism.core.model.Booking;
import com.vibecoding.tourism.core.model.BookingStatus;

public interface BookingRepository extends MongoRepository<Booking, String> {

    Optional<Booking> findByBookingReference(String bookingReference);

    List<Booking> findByUserId(String userId);

    List<Booking> findByTourId(String tourId);

    List<Booking> findByPackageId(String packageId);

    List<Booking> findByStatus(BookingStatus status);

    List<Booking> findByBookingDateBetween(Instant from, Instant to);
}
