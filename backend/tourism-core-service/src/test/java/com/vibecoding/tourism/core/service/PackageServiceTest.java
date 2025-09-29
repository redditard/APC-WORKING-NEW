package com.vibecoding.tourism.core.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.verify;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.vibecoding.tourism.core.dto.PackageRequest;
import com.vibecoding.tourism.core.model.Package;
import com.vibecoding.tourism.core.repository.PackageRepository;
import com.vibecoding.tourism.core.repository.TourRepository;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;

@ExtendWith(MockitoExtension.class)
class PackageServiceTest {

    @Mock
    private PackageRepository packageRepository;

    @Mock
    private TourRepository tourRepository;

    @InjectMocks
    private PackageService packageService;

    @Test
    void createPackage_defaultsAvailableSlotsToCapacity() {
        var request = new PackageRequest(
                "tour-1",
                "Luxury Package",
                "All-inclusive",
                BigDecimal.valueOf(999.99),
                10,
                null,
                LocalDate.now(),
                LocalDate.now().plusDays(7),
                true);

        doReturn(true).when(tourRepository).existsById("tour-1");
    var saved = new Package();
    saved.setId("pkg-1");
        doReturn(saved).when(packageRepository).save(any(Package.class));

        var result = packageService.createPackage(request);
        assertThat(result.getId()).isEqualTo("pkg-1");

        ArgumentCaptor<Package> captor = ArgumentCaptor.forClass(Package.class);
        verify(packageRepository).save(captor.capture());
        assertThat(captor.getValue().getAvailableSlots()).isEqualTo(10);
    }

    @Test
    void createPackage_whenStartAfterEnd_throws() {
        var request = new PackageRequest(
                "tour-1",
                "Luxury Package",
                "All-inclusive",
                BigDecimal.valueOf(999.99),
                10,
                null,
                LocalDate.now().plusDays(5),
                LocalDate.now(),
                true);

        doReturn(true).when(tourRepository).existsById("tour-1");

        assertThrows(InvalidOperationException.class, () -> packageService.createPackage(request));
    }

    @Test
    void updatePackage_persistsChanges() {
    var existing = new Package();
    existing.setId("pkg-1");
    existing.setTourId("tour-1");
    existing.setAvailableSlots(5);
    existing.setCapacity(10);
    existing.setStartDate(LocalDate.now());
    existing.setEndDate(LocalDate.now().plusDays(5));

        doReturn(Optional.of(existing)).when(packageRepository).findById("pkg-1");
        doReturn(true).when(tourRepository).existsById("tour-2");
        doReturn(existing).when(packageRepository).save(existing);

        var request = new PackageRequest(
                "tour-2",
                "Updated",
                "Desc",
                BigDecimal.valueOf(1299.00),
                20,
                18,
                LocalDate.now(),
                LocalDate.now().plusDays(10),
                false);

        var updated = packageService.updatePackage("pkg-1", request);

        assertThat(updated.getTourId()).isEqualTo("tour-2");
        assertThat(updated.getAvailableSlots()).isEqualTo(18);
        verify(packageRepository).save(existing);
    }
}
