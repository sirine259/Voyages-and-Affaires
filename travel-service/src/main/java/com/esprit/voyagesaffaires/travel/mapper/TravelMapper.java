package com.esprit.voyagesaffaires.travel.mapper;

import com.esprit.voyagesaffaires.travel.dto.TravelDTO;
import com.esprit.voyagesaffaires.travel.model.Travel;
import com.esprit.voyagesaffaires.travel.model.TravelParticipant;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TravelMapper {

    public TravelDTO toDTO(Travel travel) {
        if (travel == null) {
            return null;
        }

        TravelDTO dto = new TravelDTO();
        dto.setId(travel.getId());
        dto.setTitle(travel.getTitle());
        dto.setDescription(travel.getDescription());
        dto.setDestination(travel.getDestination());
        dto.setDepartureLocation(travel.getDepartureLocation());
        dto.setStartDate(travel.getStartDate());
        dto.setEndDate(travel.getEndDate());
        dto.setDepartureTime(travel.getDepartureTime());
        dto.setArrivalTime(travel.getArrivalTime());
        dto.setMaxParticipants(travel.getMaxParticipants());
        dto.setCurrentParticipants(travel.getCurrentParticipants());
        dto.setCostPerPerson(travel.getCostPerPerson());
        dto.setStatus(travel.getStatus());
        dto.setType(travel.getType());
        dto.setBusinessDomain(travel.getBusinessDomain());
        dto.setTravelerUsername(travel.getTravelerUsername());
        dto.setEntrepriseId(travel.getEntrepriseId());
        dto.setRequirements(travel.getRequirements());
        dto.setTransportationMode(travel.getTransportationMode());
        dto.setAccommodationDetails(travel.getAccommodationDetails());
        dto.setCreatedAt(travel.getCreatedAt());
        dto.setUpdatedAt(travel.getUpdatedAt());

        if (travel.getParticipants() != null) {
            List<String> participantUsernames = travel.getParticipants().stream()
                    .map(TravelParticipant::getParticipantUsername)
                    .collect(Collectors.toList());
            dto.setParticipantUsernames(participantUsernames);
        }

        return dto;
    }
}
