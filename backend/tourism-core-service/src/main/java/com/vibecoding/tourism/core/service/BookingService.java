package com.vibecoding.tourism.core.service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vibecoding.tourism.core.dto.BookingRequest;
import com.vibecoding.tourism.core.model.Booking;
import com.vibecoding.tourism.core.model.BookingHistoryEntry;
import com.vibecoding.tourism.core.model.BookingStatus;
import com.vibecoding.tourism.core.model.User;
import com.vibecoding.tourism.core.repository.BookingRepository;
import com.vibecoding.tourism.core.repository.PackageRepository;
import com.vibecoding.tourism.core.repository.TourRepository;
import com.vibecoding.tourism.core.repository.UserRepository;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;
import com.vibecoding.tourism.core.service.exception.ResourceNotFoundException;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PackageRepository packageRepository;
    private final TourRepository tourRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, PackageRepository packageRepository,
            TourRepository tourRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.packageRepository = packageRepository;
        this.tourRepository = tourRepository;
        this.userRepository = userRepository;
    }

    public Booking createBooking(BookingRequest request) {
        var user = fetchUser(request.userId());
        var tour = tourRepository.findById(request.tourId())
                .orElseThrow(() -> new ResourceNotFoundException("Tour not found: " + request.tourId()));
        var pkg = packageRepository.findById(request.packageId())
                .orElseThrow(() -> new ResourceNotFoundException("Package not found: " + request.packageId()));

        if (!pkg.isActive()) {
            throw new InvalidOperationException("Package is not active.");
        }
        if (!pkg.getTourId().equals(tour.getId())) {
            throw new InvalidOperationException("Package does not belong to the specified tour.");
        }
        if (pkg.getAvailableSlots() == null) {
            pkg.setAvailableSlots(pkg.getCapacity());
        }
        if (pkg.getAvailableSlots() < request.travelers()) {
            throw new InvalidOperationException("Not enough available slots for this package.");
        }

        pkg.setAvailableSlots(pkg.getAvailableSlots() - request.travelers());
        try {
            packageRepository.save(pkg);
        } catch (OptimisticLockingFailureException ex) {
            throw new InvalidOperationException("Package availability changed. Please retry.");
        }

        var totalAmount = pkg.getPricePerPerson().multiply(BigDecimal.valueOf(request.travelers()));
    var history = new ArrayList<BookingHistoryEntry>();
    history.add(new BookingHistoryEntry(
        "BOOKING_CREATED",
        user.getEmail(),
        request.notes(),
        Instant.now()));

    var booking = new Booking();
    booking.setBookingReference(generateReference());
    booking.setUserId(user.getId());
    booking.setTourId(tour.getId());
    booking.setPackageId(pkg.getId());
    booking.setTravelers(request.travelers());
    booking.setBookingDate(Instant.now());
    booking.setTravelDate(request.travelDate());
    booking.setTotalAmount(totalAmount);
    booking.setStatus(BookingStatus.CONFIRMED);
    booking.setHistory(history);

        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(String bookingId, String performedBy, String reason) {
        var booking = getBookingById(bookingId);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new InvalidOperationException("Booking already cancelled.");
        }
        if (booking.getStatus() == BookingStatus.COMPLETED) {
            throw new InvalidOperationException("Completed bookings cannot be cancelled.");
        }

    booking.setStatus(BookingStatus.CANCELLED);
    booking.getHistory().add(new BookingHistoryEntry(
        "BOOKING_CANCELLED",
        performedBy,
        reason,
        Instant.now()));

        packageRepository.findById(booking.getPackageId()).ifPresent(pkg -> {
            pkg.setAvailableSlots(pkg.getAvailableSlots() + booking.getTravelers());
            packageRepository.save(pkg);
        });

        return bookingRepository.save(booking);
    }

    public Booking markCompleted(String bookingId, String performedBy) {
        var booking = getBookingById(bookingId);
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new InvalidOperationException("Only confirmed bookings can be completed.");
        }

    booking.setStatus(BookingStatus.COMPLETED);
    booking.getHistory().add(new BookingHistoryEntry(
        "BOOKING_COMPLETED",
        performedBy,
        null,
        Instant.now()));

        return bookingRepository.save(booking);
    }

    @Transactional(readOnly = true)
    public Booking getBookingById(String id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + id));
    }

    @Transactional(readOnly = true)
    public Booking getBookingByReference(String reference) {
        return bookingRepository.findByBookingReference(reference)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + reference));
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsForUser(String userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsForTour(String tourId) {
        return bookingRepository.findByTourId(tourId);
    }

    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    private User fetchUser(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));
    }

    private String generateReference() {
        var timestamp = LocalDateTime.now(ZoneOffset.UTC).format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "BK-" + timestamp + "-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}
