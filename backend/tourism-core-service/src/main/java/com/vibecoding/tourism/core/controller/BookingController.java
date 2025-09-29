package com.vibecoding.tourism.core.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vibecoding.tourism.core.dto.BookingRequest;
import com.vibecoding.tourism.core.model.Booking;
import com.vibecoding.tourism.core.security.UserPrincipal;
import com.vibecoding.tourism.core.service.BookingService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/bookings")
@Validated
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TOURIST')")
    public ResponseEntity<Booking> createBooking(@Valid @RequestBody BookingRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        if (principal != null && principal.getAuthorities().stream()
                .noneMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
            if (!principal.getUser().getId().equals(request.userId())) {
                throw new AccessDeniedException("Authenticated user cannot create bookings for other users");
            }
        }
        return ResponseEntity.ok(bookingService.createBooking(request));
    }

    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Booking> cancelBooking(@PathVariable @NotBlank String id,
            @RequestParam(name = "reason", required = false) String reason,
            @AuthenticationPrincipal UserPrincipal principal) {
        String performedBy = principal != null ? principal.getUsername() : "system";
        return ResponseEntity.ok(bookingService.cancelBooking(id, performedBy, reason));
    }

    @PostMapping("/{id}/complete")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Booking> completeBooking(@PathVariable @NotBlank String id,
            @AuthenticationPrincipal UserPrincipal principal) {
        String performedBy = principal != null ? principal.getUsername() : "system";
        return ResponseEntity.ok(bookingService.markCompleted(id, performedBy));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TOURIST')")
    public ResponseEntity<Booking> getBooking(@PathVariable @NotBlank String id,
            @AuthenticationPrincipal UserPrincipal principal) {
        Booking booking = bookingService.getBookingById(id);
        enforceReadPermissions(principal, booking.getUserId());
        return ResponseEntity.ok(booking);
    }

    @GetMapping("/reference/{reference}")
    @PreAuthorize("hasAnyRole('ADMIN','TOURIST')")
    public ResponseEntity<Booking> getByReference(@PathVariable @NotBlank String reference,
            @AuthenticationPrincipal UserPrincipal principal) {
        Booking booking = bookingService.getBookingByReference(reference);
        enforceReadPermissions(principal, booking.getUserId());
        return ResponseEntity.ok(booking);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TOURIST')")
    public ResponseEntity<List<Booking>> listBookings(@RequestParam(name = "userId", required = false) String userId,
            @RequestParam(name = "tourId", required = false) String tourId,
            @AuthenticationPrincipal UserPrincipal principal) {
        boolean isAdmin = principal != null && principal.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin) {
            String currentUserId = principal != null ? principal.getUser().getId() : null;
            if (userId != null && !userId.equals(currentUserId)) {
                throw new AccessDeniedException("Users can only view their own bookings");
            }
            userId = currentUserId;
        }

        if (tourId != null && !tourId.isBlank()) {
            return ResponseEntity.ok(bookingService.getBookingsForTour(tourId));
        }

        if (userId != null && !userId.isBlank()) {
            return ResponseEntity.ok(bookingService.getBookingsForUser(userId));
        }

        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    private void enforceReadPermissions(UserPrincipal principal, String ownerUserId) {
        if (principal == null) {
            throw new AccessDeniedException("Authentication required");
        }
        boolean isAdmin = principal.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin && !principal.getUser().getId().equals(ownerUserId)) {
            throw new AccessDeniedException("Users can only access their own bookings");
        }
    }
}
