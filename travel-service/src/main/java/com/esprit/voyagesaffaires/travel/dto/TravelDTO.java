package com.esprit.voyagesaffaires.travel.dto;

import com.esprit.voyagesaffaires.travel.enums.TravelStatus;
import com.esprit.voyagesaffaires.travel.enums.TravelType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravelDTO {
    
    private Long id;
    private String title;
    private String description;
    private String destination;
    private String departureLocation;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Integer maxParticipants;
    private Integer currentParticipants;
    private Double costPerPerson;
    private TravelStatus status;
    private TravelType type;
    private String businessDomain;
    private String travelerUsername;
    private Long entrepriseId;
    private String requirements;
    private String transportationMode;
    private String accommodationDetails;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> participantUsernames;
}
