package com.vibecoding.tourism.core.controller;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.format.annotation.DateTimeFormat;

import com.vibecoding.tourism.core.dto.PackageRequest;
import com.vibecoding.tourism.core.model.Package;
import com.vibecoding.tourism.core.service.PackageService;
import com.vibecoding.tourism.core.service.exception.InvalidOperationException;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/api/packages")
@Validated
public class PackageController {

	private final PackageService packageService;

	public PackageController(PackageService packageService) {
		this.packageService = packageService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Package> getPackage(@PathVariable @NotBlank String id) {
		return ResponseEntity.ok(packageService.getPackageById(id));
	}

	@GetMapping
	public ResponseEntity<List<Package>> listPackages(
			@RequestParam(name = "tourId", required = false) String tourId,
			@RequestParam(name = "from", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
			@RequestParam(name = "to", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
		if (tourId == null || tourId.isBlank()) {
			if (from != null || to != null) {
				throw new InvalidOperationException("Date range filters require a tourId");
			}
			return ResponseEntity.ok(packageService.getAllPackages());
		}

		if ((from == null && to != null) || (from != null && to == null)) {
			throw new InvalidOperationException("Both from and to dates must be provided together");
		}

		if (from != null) {
			return ResponseEntity.ok(packageService.getPackagesAvailableWithin(tourId, from, to));
		}

		return ResponseEntity.ok(packageService.getPackagesForTour(tourId));
	}

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Package> createPackage(@Valid @RequestBody PackageRequest request) {
		Package created = packageService.createPackage(request);
		return ResponseEntity.created(URI.create("/api/packages/" + created.getId())).body(created);
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Package> updatePackage(@PathVariable @NotBlank String id,
			@Valid @RequestBody PackageRequest request) {
		return ResponseEntity.ok(packageService.updatePackage(id, request));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deletePackage(@PathVariable @NotBlank String id) {
		packageService.deletePackage(id);
		return ResponseEntity.noContent().build();
	}
}
