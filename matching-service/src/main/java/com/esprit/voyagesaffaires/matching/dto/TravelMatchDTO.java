package com.esprit.voyagesaffaires.matching.dto;

import com.esprit.voyagesaffaires.travel.enums.MatchStatus;
import java.time.LocalDateTime;

public class TravelMatchDTO {
    private Long id;
    private Long travelId;
    private Long matchedTravelId;
    private Double matchScore;
    private MatchStatus status;
    private String matchCriteria;
    private String proposedBy;
    private LocalDateTime respondedAt;
    private String responseNotes;

    // Constructors
    public TravelMatchDTO() {}

    public TravelMatchDTO(Long id, Long travelId, Long matchedTravelId, Double matchScore, 
                         MatchStatus status, String matchCriteria, String proposedBy,
                         LocalDateTime respondedAt, String responseNotes) {
        this.id = id;
        this.travelId = travelId;
        this.matchedTravelId = matchedTravelId;
        this.matchScore = matchScore;
        this.status = status;
        this.matchCriteria = matchCriteria;
        this.proposedBy = proposedBy;
        this.respondedAt = respondedAt;
        this.responseNotes = responseNotes;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
        return "TravelMatchDTO{" +
                "id=" + id +
                ", travelId=" + travelId +
                ", matchedTravelId=" + matchedTravelId +
                ", matchScore=" + matchScore +
                ", status=" + status +
                ", matchCriteria='" + matchCriteria + '\'' +
                ", proposedBy='" + proposedBy + '\'' +
                ", respondedAt=" + respondedAt +
                ", responseNotes='" + responseNotes + '\'' +
                '}';
    }
}
