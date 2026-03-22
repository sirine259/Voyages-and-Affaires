package com.esprit.voyagesaffaires.matching.dto;

public class TravelDTO {
    private Long id;
    private String title;
    private String description;
    private String destination;
    private String departureLocation;
    private String startDate;
    private String endDate;
    private String departureTime;
    private String arrivalTime;
    private Integer maxParticipants;
    private Integer currentParticipants;
    private Double costPerPerson;
    private String status;
    private String type;
    private String businessDomain;
    private String travelerUsername;
    private Long entrepriseId;
    private String requirements;
    private String transportationMode;
    private String accommodationDetails;

    // Constructors
    public TravelDTO() {}

    public TravelDTO(Long id, String title, String description, String destination, 
                     String departureLocation, String startDate, String endDate,
                     String departureTime, String arrivalTime, Integer maxParticipants,
                     Integer currentParticipants, Double costPerPerson, String status,
                     String type, String businessDomain, String travelerUsername,
                     Long entrepriseId, String requirements, String transportationMode,
                     String accommodationDetails) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.destination = destination;
        this.departureLocation = departureLocation;
        this.startDate = startDate;
        this.endDate = endDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.maxParticipants = maxParticipants;
        this.currentParticipants = currentParticipants;
        this.costPerPerson = costPerPerson;
        this.status = status;
        this.type = type;
        this.businessDomain = businessDomain;
        this.travelerUsername = travelerUsername;
        this.entrepriseId = entrepriseId;
        this.requirements = requirements;
        this.transportationMode = transportationMode;
        this.accommodationDetails = accommodationDetails;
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

    public String getDepartureLocation() {
        return departureLocation;
    }

    public void setDepartureLocation(String departureLocation) {
        this.departureLocation = departureLocation;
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

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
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

    public Double getCostPerPerson() {
        return costPerPerson;
    }

    public void setCostPerPerson(Double costPerPerson) {
        this.costPerPerson = costPerPerson;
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

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getTransportationMode() {
        return transportationMode;
    }

    public void setTransportationMode(String transportationMode) {
        this.transportationMode = transportationMode;
    }

    public String getAccommodationDetails() {
        return accommodationDetails;
    }

    public void setAccommodationDetails(String accommodationDetails) {
        this.accommodationDetails = accommodationDetails;
    }

    @Override
    public String toString() {
        return "TravelDTO{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", destination='" + destination + '\'' +
                ", departureLocation='" + departureLocation + '\'' +
                ", startDate='" + startDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", departureTime='" + departureTime + '\'' +
                ", arrivalTime='" + arrivalTime + '\'' +
                ", maxParticipants=" + maxParticipants +
                ", currentParticipants=" + currentParticipants +
                ", costPerPerson=" + costPerPerson +
                ", status='" + status + '\'' +
                ", type='" + type + '\'' +
                ", businessDomain='" + businessDomain + '\'' +
                ", travelerUsername='" + travelerUsername + '\'' +
                ", entrepriseId=" + entrepriseId +
                ", requirements='" + requirements + '\'' +
                ", transportationMode='" + transportationMode + '\'' +
                ", accommodationDetails='" + accommodationDetails + '\'' +
                '}';
    }
}
