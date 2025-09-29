package com.vibecoding.tourism.core.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "packages")
public class Package {

    @Id
    private String id;

    private String tourId;

    private String name;

    private String description;

    @Field("price_per_person")
    private BigDecimal pricePerPerson;

    private Integer capacity;

    @Field("available_slots")
    private Integer availableSlots;

    @Field("start_date")
    private LocalDate startDate;

    @Field("end_date")
    private LocalDate endDate;

    @Field("is_active")
    private boolean active;

    @Version
    private Long version;

    public Package() {
    }

    public Package(String id, String tourId, String name, String description, BigDecimal pricePerPerson,
            Integer capacity, Integer availableSlots, LocalDate startDate, LocalDate endDate, boolean active,
            Long version) {
        this.id = id;
        this.tourId = tourId;
        this.name = name;
        this.description = description;
        this.pricePerPerson = pricePerPerson;
        this.capacity = capacity;
        this.availableSlots = availableSlots;
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = active;
        this.version = version;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTourId() {
        return tourId;
    }

    public void setTourId(String tourId) {
        this.tourId = tourId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPricePerPerson() {
        return pricePerPerson;
    }

    public void setPricePerPerson(BigDecimal pricePerPerson) {
        this.pricePerPerson = pricePerPerson;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getAvailableSlots() {
        return availableSlots;
    }

    public void setAvailableSlots(Integer availableSlots) {
        this.availableSlots = availableSlots;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}
