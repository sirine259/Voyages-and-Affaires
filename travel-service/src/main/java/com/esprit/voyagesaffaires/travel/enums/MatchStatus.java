package com.esprit.voyagesaffaires.travel.enums;

public enum MatchStatus {
    PENDING("En attente"),
    ACCEPTED("Accepté"),
    REJECTED("Rejeté"),
    EXPIRED("Expiré"),
    CANCELLED("Annulé");

    private final String description;

    MatchStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}
