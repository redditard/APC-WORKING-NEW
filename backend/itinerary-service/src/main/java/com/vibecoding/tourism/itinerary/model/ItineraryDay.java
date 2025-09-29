package com.vibecoding.tourism.itinerary.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Field;

public class ItineraryDay {

    @Field("day_number")
    private Integer dayNumber;

    private String title;

    private String summary;

    private List<ItineraryActivity> activities = new ArrayList<>();

    public ItineraryDay() {
    }

    public ItineraryDay(Integer dayNumber, String title, String summary, List<ItineraryActivity> activities) {
        this.dayNumber = dayNumber;
        this.title = title;
        this.summary = summary;
        if (activities != null) {
            this.activities = activities;
        }
    }

    public Integer getDayNumber() {
        return dayNumber;
    }

    public void setDayNumber(Integer dayNumber) {
        this.dayNumber = dayNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public List<ItineraryActivity> getActivities() {
        return activities;
    }

    public void setActivities(List<ItineraryActivity> activities) {
        this.activities = activities != null ? activities : new ArrayList<>();
    }
}
