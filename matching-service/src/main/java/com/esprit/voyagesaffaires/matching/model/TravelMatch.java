package com.esprit.voyagesaffaires.matching.model;

import com.esprit.voyagesaffaires.travel.enums.MatchStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "travel_matches")
public class TravelMatch extends BaseEntity {
    
    @Column(name = "travel_id", nullable = false)
    private Long travelId;
    
    @Column(name = "matched_travel_id", nullable = false)
    private Long matchedTravelId;
    
    @Column(name = "match_score", nullable = false)
    private Double matchScore;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private MatchStatus status;
    
    @Column(name = "match_criteria", length = 500)
    private String matchCriteria;
    
    @Column(name = "proposed_by")
    private String proposedBy;
    
    @Column(name = "responded_at")
    private LocalDateTime respondedAt;
    
    @Column(name = "response_notes", length = 1000)
    private String responseNotes;

    // Constructors
    public TravelMatch() {}

    public TravelMatch(Long travelId, Long matchedTravelId, Double matchScore, 
                      MatchStatus status, String matchCriteria) {
        this.travelId = travelId;
        this.matchedTravelId = matchedTravelId;
        this.matchScore = matchScore;
        this.status = status;
        this.matchCriteria = matchCriteria;
    }

    // Getters and Setters
    public Long getTravelId() {
        return travelId;
    }

    public void setTravelId(Long travelId) {
        this.travelId = travelId;
    }

    public Long getMatchedTravelId() {
        return matchedTravelId;
    }

    public void setMatchedTravelId(Long matchedTravelId) {
        this.matchedTravelId = matchedTravelId;
    }

    public Double getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(Double matchScore) {
        this.matchScore = matchScore;
    }

    public MatchStatus getStatus() {
        return status;
    }

    public void setStatus(MatchStatus status) {
        this.status = status;
    }

    public String getMatchCriteria() {
        return matchCriteria;
    }

    public void setMatchCriteria(String matchCriteria) {
        this.matchCriteria = matchCriteria;
    }

    public String getProposedBy() {
        return proposedBy;
    }

    public void setProposedBy(String proposedBy) {
        this.proposedBy = proposedBy;
    }

    public LocalDateTime getRespondedAt() {
        return respondedAt;
    }

    public void setRespondedAt(LocalDateTime respondedAt) {
        this.respondedAt = respondedAt;
    }

    public String getResponseNotes() {
        return responseNotes;
    }

    public void setResponseNotes(String responseNotes) {
        this.responseNotes = responseNotes;
    }

    @Override
    public String toString() {
        return "TravelMatch{" +
                "id=" + getId() +
                ", travelId=" + travelId +
                ", matchedTravelId=" + matchedTravelId +
                ", matchScore=" + matchScore +
                ", status=" + status +
                ", matchCriteria='" + matchCriteria + '\'' +
                ", proposedBy='" + proposedBy + '\'' +
                ", respondedAt=" + respondedAt +
                ", responseNotes='" + responseNotes + '\'' +
                ", createdAt=" + getCreatedAt() +
                ", updatedAt=" + getUpdatedAt() +
                '}';
    }
}
