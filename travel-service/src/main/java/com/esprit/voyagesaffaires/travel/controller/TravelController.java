package com.esprit.voyagesaffaires.travel.controller;

import com.esprit.voyagesaffaires.travel.dto.CreateTravelRequest;
import com.esprit.voyagesaffaires.travel.dto.TravelDTO;
import com.esprit.voyagesaffaires.travel.enums.TravelStatus;
import com.esprit.voyagesaffaires.travel.enums.TravelType;
import com.esprit.voyagesaffaires.travel.service.TravelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/travels")
@RequiredArgsConstructor
@Tag(name = "Travels", description = "Travel management endpoints")
public class TravelController {

    private final TravelService travelService;

    @GetMapping
    @Operation(summary = "Get all travels")
    public ResponseEntity<List<TravelDTO>> getAllTravels() {
        List<TravelDTO> travels = travelService.getAllTravels();
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get travel by ID")
    public ResponseEntity<TravelDTO> getTravelById(@PathVariable Long id) {
        TravelDTO travel = travelService.getTravelById(id);
        return ResponseEntity.ok(travel);
    }

    @PostMapping
    @Operation(summary = "Create new travel")
    public ResponseEntity<TravelDTO> createTravel(
            @Valid @RequestBody CreateTravelRequest request,
            @RequestHeader("X-Username") String travelerUsername) {
        TravelDTO travel = travelService.createTravel(request, travelerUsername);
        return ResponseEntity.status(HttpStatus.CREATED).body(travel);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get travels by status")
    public ResponseEntity<List<TravelDTO>> getTravelsByStatus(@PathVariable TravelStatus status) {
        List<TravelDTO> travels = travelService.getTravelsByStatus(status);
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/traveler/{travelerUsername}")
    @Operation(summary = "Get travels by traveler")
    public ResponseEntity<List<TravelDTO>> getTravelsByTraveler(@PathVariable String travelerUsername) {
        List<TravelDTO> travels = travelService.getTravelsByTraveler(travelerUsername);
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/search/destination")
    @Operation(summary = "Search travels by destination")
    public ResponseEntity<List<TravelDTO>> searchTravelsByDestination(@RequestParam String destination) {
        List<TravelDTO> travels = travelService.searchTravelsByDestination(destination);
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "Get travels by type")
    public ResponseEntity<List<TravelDTO>> getTravelsByType(@PathVariable TravelType type) {
        List<TravelDTO> travels = travelService.getTravelsByType(type);
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/search/business-domain")
    @Operation(summary = "Search travels by business domain")
    public ResponseEntity<List<TravelDTO>> searchTravelsByBusinessDomain(@RequestParam String businessDomain) {
        List<TravelDTO> travels = travelService.searchTravelsByBusinessDomain(businessDomain);
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/available")
    @Operation(summary = "Get available travels")
    public ResponseEntity<List<TravelDTO>> getAvailableTravels() {
        List<TravelDTO> travels = travelService.getAvailableTravels();
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/date-range")
    @Operation(summary = "Get travels by date range")
    public ResponseEntity<List<TravelDTO>> getTravelsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<TravelDTO> travels = travelService.getTravelsByDateRange(startDate, endDate);
        return ResponseEntity.ok(travels);
    }

    @PostMapping("/{id}/join")
    @Operation(summary = "Join a travel")
    public ResponseEntity<TravelDTO> joinTravel(
            @PathVariable Long id,
            @RequestHeader("X-Username") String participantUsername) {
        TravelDTO travel = travelService.joinTravel(id, participantUsername);
        return ResponseEntity.ok(travel);
    }

    @PostMapping("/{id}/leave")
    @Operation(summary = "Leave a travel")
    public ResponseEntity<TravelDTO> leaveTravel(
            @PathVariable Long id,
            @RequestHeader("X-Username") String participantUsername) {
        TravelDTO travel = travelService.leaveTravel(id, participantUsername);
        return ResponseEntity.ok(travel);
    }

    @GetMapping("/matching")
    @Operation(summary = "Find matching travels")
    public ResponseEntity<List<TravelDTO>> findMatchingTravels(
            @RequestParam String destination,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<TravelDTO> travels = travelService.findMatchingTravels(destination, startDate, endDate);
        return ResponseEntity.ok(travels);
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update travel status")
    public ResponseEntity<TravelDTO> updateTravelStatus(
            @PathVariable Long id,
            @RequestParam TravelStatus status) {
        TravelDTO travel = travelService.updateTravelStatus(id, status);
        return ResponseEntity.ok(travel);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete travel")
    public ResponseEntity<Void> deleteTravel(@PathVariable Long id) {
        travelService.deleteTravel(id);
        return ResponseEntity.noContent().build();
    }
}
