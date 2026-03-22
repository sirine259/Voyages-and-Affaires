package com.esprit.voyagesaffaires.matching.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BulkMatchActionDTO {
    
    @NotEmpty(message = "La liste des IDs de matches est obligatoire")
    private List<Long> matchIds;
    
    @NotNull(message = "Le nom d'utilisateur est obligatoire")
    private String username;
    
    private String reason;

    // Constructors
    public BulkMatchActionDTO() {}

    public BulkMatchActionDTO(List<Long> matchIds, String username, String reason) {
        this.matchIds = matchIds;
        this.username = username;
        this.reason = reason;
    }

    // Getters and Setters
    public List<Long> getMatchIds() {
        return matchIds;
    }

    public void setMatchIds(List<Long> matchIds) {
        this.matchIds = matchIds;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "BulkMatchActionDTO{" +
                "matchIds=" + matchIds +
                ", username='" + username + '\'' +
                ", reason='" + reason + '\'' +
                '}';
    }
}
