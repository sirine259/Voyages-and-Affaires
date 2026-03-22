package com.esprit.voyagesaffaires.travel.model;

import com.esprit.voyagesaffaires.travel.enums.MatchStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "travel_matches")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class TravelMatch extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_travel_id", nullable = false)
    private Travel sourceTravel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_travel_id", nullable = false)
    private Travel targetTravel;

    @Column(name = "compatibility_score")
    private Double compatibilityScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MatchStatus status = MatchStatus.PENDING;

    @Column(name = "match_reason")
    private String matchReason;
}
