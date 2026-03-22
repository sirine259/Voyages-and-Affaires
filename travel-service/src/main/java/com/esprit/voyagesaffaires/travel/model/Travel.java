package com.esprit.voyagesaffaires.travel.model;

import com.esprit.voyagesaffaires.travel.enums.TravelStatus;
import com.esprit.voyagesaffaires.travel.enums.TravelType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "travels")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Travel extends BaseEntity {

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String destination;

    @Column(name = "departure_location")
    private String departureLocation;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "departure_time")
    private LocalDateTime departureTime;

    @Column(name = "arrival_time")
    private LocalDateTime arrivalTime;

    @Column(name = "max_participants")
    private Integer maxParticipants;

    @Column(name = "current_participants")
    private Integer currentParticipants = 0;

    @Column(name = "cost_per_person")
    private Double costPerPerson;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TravelStatus status = TravelStatus.OPEN;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TravelType type;

    @Column(name = "business_domain")
    private String businessDomain;

    @Column(name = "traveler_username", nullable = false)
    private String travelerUsername;

    @Column(name = "entreprise_id")
    private Long entrepriseId;

    @Column(name = "requirements")
    private String requirements;

    @Column(name = "transportation_mode")
    private String transportationMode;

    @Column(name = "accommodation_details")
    private String accommodationDetails;

    @OneToMany(mappedBy = "travel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TravelParticipant> participants;

    @OneToMany(mappedBy = "sourceTravel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TravelMatch> matches;
}
