package com.esprit.voyagesaffaires.matching.dto;

public class MatchingStatisticsDTO {
    private long totalMatches;
    private long pendingMatches;
    private long acceptedMatches;
    private long rejectedMatches;
    private long expiredMatches;
    private double averageMatchScore;
    private long totalSuccessfulMatches;

    // Constructors
    public MatchingStatisticsDTO() {}

    public MatchingStatisticsDTO(long totalMatches, long pendingMatches, long acceptedMatches, long rejectedMatches) {
        this.totalMatches = totalMatches;
        this.pendingMatches = pendingMatches;
        this.acceptedMatches = acceptedMatches;
        this.rejectedMatches = rejectedMatches;
    }

    public MatchingStatisticsDTO(long totalMatches, long pendingMatches, long acceptedMatches, 
                                long rejectedMatches, long expiredMatches, double averageMatchScore, 
                                long totalSuccessfulMatches) {
        this.totalMatches = totalMatches;
        this.pendingMatches = pendingMatches;
        this.acceptedMatches = acceptedMatches;
        this.rejectedMatches = rejectedMatches;
        this.expiredMatches = expiredMatches;
        this.averageMatchScore = averageMatchScore;
        this.totalSuccessfulMatches = totalSuccessfulMatches;
    }

    // Getters and Setters
    public long getTotalMatches() {
        return totalMatches;
    }

    public void setTotalMatches(long totalMatches) {
        this.totalMatches = totalMatches;
    }

    public long getPendingMatches() {
        return pendingMatches;
    }

    public void setPendingMatches(long pendingMatches) {
        this.pendingMatches = pendingMatches;
    }

    public long getAcceptedMatches() {
        return acceptedMatches;
    }

    public void setAcceptedMatches(long acceptedMatches) {
        this.acceptedMatches = acceptedMatches;
    }

    public long getRejectedMatches() {
        return rejectedMatches;
    }

    public void setRejectedMatches(long rejectedMatches) {
        this.rejectedMatches = rejectedMatches;
    }

    public long getExpiredMatches() {
        return expiredMatches;
    }

    public void setExpiredMatches(long expiredMatches) {
        this.expiredMatches = expiredMatches;
    }

    public double getAverageMatchScore() {
        return averageMatchScore;
    }

    public void setAverageMatchScore(double averageMatchScore) {
        this.averageMatchScore = averageMatchScore;
    }

    public long getTotalSuccessfulMatches() {
        return totalSuccessfulMatches;
    }

    public void setTotalSuccessfulMatches(long totalSuccessfulMatches) {
        this.totalSuccessfulMatches = totalSuccessfulMatches;
    }

    @Override
    public String toString() {
        return "MatchingStatisticsDTO{" +
                "totalMatches=" + totalMatches +
                ", pendingMatches=" + pendingMatches +
                ", acceptedMatches=" + acceptedMatches +
                ", rejectedMatches=" + rejectedMatches +
                ", expiredMatches=" + expiredMatches +
                ", averageMatchScore=" + averageMatchScore +
                ", totalSuccessfulMatches=" + totalSuccessfulMatches +
                '}';
    }
}
