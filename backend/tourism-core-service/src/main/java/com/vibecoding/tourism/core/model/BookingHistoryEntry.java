package com.vibecoding.tourism.core.model;

import java.time.Instant;

import org.springframework.data.mongodb.core.mapping.Field;

public class BookingHistoryEntry {

    private String action;

    private String performedBy;

    private String notes;

    @Field("performed_at")
    private Instant performedAt;

    public BookingHistoryEntry() {
    }

    public BookingHistoryEntry(String action, String performedBy, String notes, Instant performedAt) {
        this.action = action;
        this.performedBy = performedBy;
        this.notes = notes;
        this.performedAt = performedAt;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(Instant performedAt) {
        this.performedAt = performedAt;
    }
}
