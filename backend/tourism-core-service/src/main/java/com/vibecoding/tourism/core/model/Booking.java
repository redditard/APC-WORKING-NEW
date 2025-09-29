package com.vibecoding.tourism.core.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "bookings")
public class Booking {

    @Id
    private String id;

    @Field("booking_reference")
    private String bookingReference;

    private String userId;

    private String tourId;

    private String packageId;

    private Integer travelers;

    @Field("booking_date")
    private Instant bookingDate;

    @Field("travel_date")
    private LocalDate travelDate;

    @Field("total_amount")
    private BigDecimal totalAmount;

    private BookingStatus status;

    private List<BookingHistoryEntry> history = new ArrayList<>();

    public Booking() {
    }

    public Booking(String id, String bookingReference, String userId, String tourId, String packageId, Integer travelers,
            Instant bookingDate, LocalDate travelDate, BigDecimal totalAmount, BookingStatus status,
            List<BookingHistoryEntry> history) {
        this.id = id;
        this.bookingReference = bookingReference;
        this.userId = userId;
        this.tourId = tourId;
        this.packageId = packageId;
        this.travelers = travelers;
        this.bookingDate = bookingDate;
        this.travelDate = travelDate;
        this.totalAmount = totalAmount;
        this.status = status;
        if (history != null) {
            this.history = history;
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public void setBookingReference(String bookingReference) {
        this.bookingReference = bookingReference;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTourId() {
        return tourId;
    }

    public void setTourId(String tourId) {
        this.tourId = tourId;
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public Integer getTravelers() {
        return travelers;
    }

    public void setTravelers(Integer travelers) {
        this.travelers = travelers;
    }

    public Instant getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Instant bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public List<BookingHistoryEntry> getHistory() {
        return history;
    }

    public void setHistory(List<BookingHistoryEntry> history) {
        this.history = history != null ? history : new ArrayList<>();
    }
}
