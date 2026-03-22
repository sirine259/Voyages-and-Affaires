package com.esprit.voyagesaffaires.travel.dto;

import com.esprit.voyagesaffaires.travel.enums.TravelType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CreateTravelRequest {
    
    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    @NotBlank(message = "Destination is required")
    private String destination;
    
    private String departureLocation;
    
    @NotNull(message = "Start date is required")
    @Future(message = "Start date must be in the future")
    private LocalDate startDate;
    
    @NotNull(message = "End date is required")
    @Future(message = "End date must be in the future")
    private LocalDate endDate;
    
    private LocalDateTime departureTime;
    
    private LocalDateTime arrivalTime;
    
    @Min(value = 1, message = "Max participants must be at least 1")
    @Max(value = 50, message = "Max participants cannot exceed 50")
    private Integer maxParticipants;
    
    @PositiveOrZero(message = "Cost per person must be positive or zero")
    private Double costPerPerson;
    
    @NotNull(message = "Travel type is required")
    private TravelType type;
    
    private String businessDomain;
    
    private String requirements;
    
    private String transportationMode;
    
    private String accommodationDetails;
}
