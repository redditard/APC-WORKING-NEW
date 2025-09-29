package com.vibecoding.tourism.itinerary.controller;

import java.time.Instant;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.vibecoding.tourism.itinerary.service.ItineraryServiceException;

@RestControllerAdvice
public class ItineraryExceptionHandler {

    @ExceptionHandler(ItineraryServiceException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(ItineraryServiceException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "timestamp", Instant.now(),
                        "status", HttpStatus.NOT_FOUND.value(),
                        "error", HttpStatus.NOT_FOUND.getReasonPhrase(),
                        "message", ex.getMessage()));
    }
}
