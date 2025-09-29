package com.vibecoding.tourism.core.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vibecoding.tourism.core.dto.PackageRequest;
import com.vibecoding.tourism.core.model.Package;
import com.vibecoding.tourism.core.repository.PackageRepository;
import com.vibecoding.tourism.core.repository.TourRepository;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;
import com.vibecoding.tourism.core.service.exception.ResourceNotFoundException;

@Service
@Transactional
public class PackageService {

    private final PackageRepository packageRepository;
    private final TourRepository tourRepository;

    public PackageService(PackageRepository packageRepository, TourRepository tourRepository) {
        this.packageRepository = packageRepository;
        this.tourRepository = tourRepository;
    }

    @Transactional(readOnly = true)
    public List<Package> getAllPackages() {
        return packageRepository.findAll();
    }

    public Package createPackage(PackageRequest request) {
        validateTourExists(request.tourId());
        validateDateRange(request.startDate(), request.endDate());

        var pkg = new Package();
        pkg.setTourId(request.tourId());
        pkg.setName(request.name());
        pkg.setDescription(request.description());
        pkg.setPricePerPerson(request.pricePerPerson());
        pkg.setCapacity(request.capacity());
        var availableSlots = request.availableSlots() != null ? request.availableSlots() : request.capacity();
        pkg.setAvailableSlots(availableSlots);
        pkg.setStartDate(request.startDate());
        pkg.setEndDate(request.endDate());
        pkg.setActive(request.active());

        return packageRepository.save(pkg);
    }

    public Package updatePackage(String id, PackageRequest request) {
        var existing = getPackageById(id);
        validateTourExists(request.tourId());
        validateDateRange(request.startDate(), request.endDate());

        existing.setTourId(request.tourId());
        existing.setName(request.name());
        existing.setDescription(request.description());
        existing.setPricePerPerson(request.pricePerPerson());
        existing.setCapacity(request.capacity());
        existing.setAvailableSlots(request.availableSlots() != null ? request.availableSlots() : request.capacity());
        existing.setStartDate(request.startDate());
        existing.setEndDate(request.endDate());
        existing.setActive(request.active());

        try {
            return packageRepository.save(existing);
        } catch (OptimisticLockingFailureException ex) {
            throw new InvalidOperationException("Package was updated by another request. Please retry.");
        }
    }

    public void deletePackage(String id) {
        if (!packageRepository.existsById(id)) {
            throw new ResourceNotFoundException("Package not found: " + id);
        }
        packageRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Package getPackageById(String id) {
        return packageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Package> getPackagesForTour(String tourId) {
        if (tourId == null || tourId.isBlank()) {
            return getAllPackages();
        }
        return packageRepository.findByTourId(tourId);
    }

    @Transactional(readOnly = true)
    public List<Package> getPackagesAvailableWithin(String tourId, LocalDate from, LocalDate to) {
        return packageRepository.findByTourIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(tourId, from, to);
    }

    private void validateTourExists(String tourId) {
        if (!tourRepository.existsById(tourId)) {
            throw new ResourceNotFoundException("Tour not found: " + tourId);
        }
    }

    private void validateDateRange(LocalDate start, LocalDate end) {
        if (start.isAfter(end)) {
            throw new InvalidOperationException("Package start date cannot be after end date.");
        }
    }
}
