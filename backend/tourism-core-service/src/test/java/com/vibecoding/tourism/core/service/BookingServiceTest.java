package com.vibecoding.tourism.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.OptimisticLockingFailureException;

import com.vibecoding.tourism.core.dto.BookingRequest;
import com.vibecoding.tourism.core.model.Booking;
import com.vibecoding.tourism.core.model.BookingStatus;
import com.vibecoding.tourism.core.model.Package;
import com.vibecoding.tourism.core.model.Tour;
import com.vibecoding.tourism.core.model.User;
import com.vibecoding.tourism.core.repository.BookingRepository;
import com.vibecoding.tourism.core.repository.PackageRepository;
import com.vibecoding.tourism.core.repository.TourRepository;
import com.vibecoding.tourism.core.repository.UserRepository;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private PackageRepository packageRepository;

    @Mock
    private TourRepository tourRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void createBooking_reservesSlotsAndSavesHistory() {
        var request = new BookingRequest(
                "user-1",
                "tour-1",
                "pkg-1",
                LocalDate.now().plusDays(10),
                2,
                "Excited!");

        var user = new User();
        user.setId("user-1");
        user.setEmail("traveler@example.com");
        var tour = new Tour();
        tour.setId("tour-1");
        var pkg = new Package();
        pkg.setId("pkg-1");
        pkg.setTourId("tour-1");
        pkg.setActive(true);
        pkg.setPricePerPerson(BigDecimal.valueOf(1200));
        pkg.setCapacity(10);
        pkg.setAvailableSlots(5);

        doReturn(Optional.of(user)).when(userRepository).findById("user-1");
        doReturn(Optional.of(tour)).when(tourRepository).findById("tour-1");
        doReturn(Optional.of(pkg)).when(packageRepository).findById("pkg-1");
        doAnswer(invocation -> invocation.getArgument(0)).when(packageRepository).save(any(Package.class));
        doAnswer(invocation -> invocation.getArgument(0)).when(bookingRepository).save(any(Booking.class));

        var booking = bookingService.createBooking(request);

        assertThat(pkg.getAvailableSlots()).isEqualTo(3);
        assertThat(booking.getTotalAmount()).isEqualByComparingTo(BigDecimal.valueOf(2400));
        assertThat(booking.getHistory()).hasSize(1);
        assertThat(booking.getStatus()).isEqualTo(BookingStatus.CONFIRMED);
        verify(packageRepository).save(pkg);
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    void createBooking_whenInsufficientSlots_throws() {
        var request = new BookingRequest(
                "user-1",
                "tour-1",
                "pkg-1",
                LocalDate.now().plusDays(10),
                6,
                null);

        var user = new User();
        user.setId("user-1");
        var tour = new Tour();
        tour.setId("tour-1");
        var pkg = new Package();
        pkg.setId("pkg-1");
        pkg.setTourId("tour-1");
        pkg.setActive(true);
        pkg.setPricePerPerson(BigDecimal.valueOf(1200));
        pkg.setCapacity(5);
        pkg.setAvailableSlots(5);

        doReturn(Optional.of(user)).when(userRepository).findById("user-1");
        doReturn(Optional.of(tour)).when(tourRepository).findById("tour-1");
        doReturn(Optional.of(pkg)).when(packageRepository).findById("pkg-1");

        assertThrows(InvalidOperationException.class, () -> bookingService.createBooking(request));
    }

    @Test
    void createBooking_whenOptimisticLockingFails_throws() {
        var request = new BookingRequest(
                "user-1",
                "tour-1",
                "pkg-1",
                LocalDate.now().plusDays(10),
                2,
                null);

        var user = new User();
        user.setId("user-1");
        var tour = new Tour();
        tour.setId("tour-1");
        var pkg = new Package();
        pkg.setId("pkg-1");
        pkg.setTourId("tour-1");
        pkg.setActive(true);
        pkg.setPricePerPerson(BigDecimal.valueOf(1200));
        pkg.setCapacity(5);
        pkg.setAvailableSlots(5);

        doReturn(Optional.of(user)).when(userRepository).findById("user-1");
        doReturn(Optional.of(tour)).when(tourRepository).findById("tour-1");
        doReturn(Optional.of(pkg)).when(packageRepository).findById("pkg-1");
        doAnswer(invocation -> {
            throw new OptimisticLockingFailureException("conflict");
        }).when(packageRepository).save(any(Package.class));

        assertThrows(InvalidOperationException.class, () -> bookingService.createBooking(request));
    }

    @Test
    void cancelBooking_updatesStatusAndRestoresSlots() {
        var booking = new Booking();
        booking.setId("bk-1");
        booking.setPackageId("pkg-1");
        booking.setTravelers(2);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setHistory(new java.util.ArrayList<>());

        var pkg = new Package();
        pkg.setId("pkg-1");
        pkg.setAvailableSlots(3);

        doReturn(Optional.of(booking)).when(bookingRepository).findById("bk-1");
        doReturn(Optional.of(pkg)).when(packageRepository).findById("pkg-1");
        doAnswer(invocation -> invocation.getArgument(0)).when(packageRepository).save(any(Package.class));
        doAnswer(invocation -> invocation.getArgument(0)).when(bookingRepository).save(any(Booking.class));

        var updated = bookingService.cancelBooking("bk-1", "admin", "Customer request");

        assertThat(updated.getStatus()).isEqualTo(BookingStatus.CANCELLED);
        assertThat(updated.getHistory()).hasSize(1);
        assertThat(pkg.getAvailableSlots()).isEqualTo(5);
        verify(bookingRepository).save(booking);
    }
}
