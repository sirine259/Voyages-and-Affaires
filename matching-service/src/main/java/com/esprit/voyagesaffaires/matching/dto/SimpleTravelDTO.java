package com.esprit.voyagesaffaires.matching.dto;

public class SimpleTravelDTO {
    private Long id;
    private String title;
    private String description;
    private String destination;
    private String startDate;
    private String endDate;
    private Integer maxParticipants;
    private Integer currentParticipants;
    private String status;
    private String type;
    private String businessDomain;
    private String travelerUsername;
    private Long entrepriseId;

    // Constructors
    public SimpleTravelDTO() {}

    public SimpleTravelDTO(Long id, String title, String description, String destination, 
                          String startDate, String endDate, Integer maxParticipants,
                          Integer currentParticipants, String status, String type,
                          String businessDomain, String travelerUsername, Long entrepriseId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxParticipants = maxParticipants;
        this.currentParticipants = currentParticipants;
        this.status = status;
        this.type = type;
        this.businessDomain = businessDomain;
        this.travelerUsername = travelerUsername;
        this.entrepriseId = entrepriseId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public Integer getCurrentParticipants() {
        return currentParticipants;
    }

    public void setCurrentParticipants(Integer currentParticipants) {
        this.currentParticipants = currentParticipants;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBusinessDomain() {
        return businessDomain;
    }

    public void setBusinessDomain(String businessDomain) {
        this.businessDomain = businessDomain;
    }

    public String getTravelerUsername() {
        return travelerUsername;
    }

    public void setTravelerUsername(String travelerUsername) {
        this.travelerUsername = travelerUsername;
    }

    public Long getEntrepriseId() {
        return entrepriseId;
    }

    public void setEntrepriseId(Long entrepriseId) {
        this.entrepriseId = entrepriseId;
    }
}
