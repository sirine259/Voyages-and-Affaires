package com.esprit.voyagesaffaires.travel.service;

import com.esprit.voyagesaffaires.travel.dto.CreateTravelRequest;
import com.esprit.voyagesaffaires.travel.dto.TravelDTO;
import com.esprit.voyagesaffaires.travel.enums.ParticipantStatus;
import com.esprit.voyagesaffaires.travel.enums.TravelStatus;
import com.esprit.voyagesaffaires.travel.enums.TravelType;
import com.esprit.voyagesaffaires.travel.mapper.TravelMapper;
import com.esprit.voyagesaffaires.travel.model.Travel;
import com.esprit.voyagesaffaires.travel.model.TravelParticipant;
import com.esprit.voyagesaffaires.travel.repository.TravelParticipantRepository;
import com.esprit.voyagesaffaires.travel.repository.TravelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TravelService {

    private final TravelRepository travelRepository;
    private final TravelParticipantRepository participantRepository;
    private final TravelMapper travelMapper;

    public List<TravelDTO> getAllTravels() {
        return travelRepository.findAll().stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TravelDTO getTravelById(Long id) {
        Travel travel = travelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Travel not found with id: " + id));
        return travelMapper.toDTO(travel);
    }

    public TravelDTO createTravel(CreateTravelRequest request, String travelerUsername) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("End date must be after start date");
        }

        Travel travel = new Travel();
        travel.setTitle(request.getTitle());
        travel.setDescription(request.getDescription());
        travel.setDestination(request.getDestination());
        travel.setDepartureLocation(request.getDepartureLocation());
        travel.setStartDate(request.getStartDate());
        travel.setEndDate(request.getEndDate());
        travel.setDepartureTime(request.getDepartureTime());
        travel.setArrivalTime(request.getArrivalTime());
        travel.setMaxParticipants(request.getMaxParticipants());
        travel.setCostPerPerson(request.getCostPerPerson());
        travel.setType(request.getType());
        travel.setBusinessDomain(request.getBusinessDomain());
        travel.setTravelerUsername(travelerUsername);
        travel.setRequirements(request.getRequirements());
        travel.setTransportationMode(request.getTransportationMode());
        travel.setAccommodationDetails(request.getAccommodationDetails());
        travel.setStatus(TravelStatus.OPEN);
        travel.setCurrentParticipants(0);

        Travel savedTravel = travelRepository.save(travel);
        return travelMapper.toDTO(savedTravel);
    }

    public List<TravelDTO> getTravelsByStatus(TravelStatus status) {
        return travelRepository.findByStatus(status).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TravelDTO> getTravelsByTraveler(String travelerUsername) {
        return travelRepository.findByTravelerUsername(travelerUsername).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TravelDTO> searchTravelsByDestination(String destination) {
        return travelRepository.findByDestinationContainingIgnoreCase(destination).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TravelDTO> getTravelsByType(TravelType type) {
        return travelRepository.findByType(type).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TravelDTO> searchTravelsByBusinessDomain(String businessDomain) {
        return travelRepository.findByBusinessDomainContainingIgnoreCase(businessDomain).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TravelDTO> getAvailableTravels() {
        return travelRepository.findAvailableTravels(TravelStatus.OPEN).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<TravelDTO> getTravelsByDateRange(LocalDate startDate, LocalDate endDate) {
        return travelRepository.findByDateRange(startDate, endDate).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TravelDTO joinTravel(Long travelId, String participantUsername) {
        Travel travel = travelRepository.findById(travelId)
                .orElseThrow(() -> new RuntimeException("Travel not found with id: " + travelId));

        if (travel.getStatus() != TravelStatus.OPEN) {
            throw new RuntimeException("Travel is not open for participation");
        }

        if (travel.getCurrentParticipants() >= travel.getMaxParticipants()) {
            throw new RuntimeException("Travel is full");
        }

        if (participantRepository.findByTravelIdAndParticipantUsername(travelId, participantUsername).isPresent()) {
            throw new RuntimeException("User is already a participant");
        }

        TravelParticipant participant = new TravelParticipant();
        participant.setTravel(travel);
        participant.setParticipantUsername(participantUsername);
        participant.setStatus(ParticipantStatus.CONFIRMED);
        participant.setJoinedAt(LocalDateTime.now());

        participantRepository.save(participant);

        travel.setCurrentParticipants(travel.getCurrentParticipants() + 1);
        Travel updatedTravel = travelRepository.save(travel);

        return travelMapper.toDTO(updatedTravel);
    }

    public TravelDTO leaveTravel(Long travelId, String participantUsername) {
        Travel travel = travelRepository.findById(travelId)
                .orElseThrow(() -> new RuntimeException("Travel not found with id: " + travelId));

        TravelParticipant participant = participantRepository.findByTravelIdAndParticipantUsername(travelId, participantUsername)
                .orElseThrow(() -> new RuntimeException("User is not a participant of this travel"));

        participantRepository.delete(participant);

        travel.setCurrentParticipants(Math.max(0, travel.getCurrentParticipants() - 1));
        Travel updatedTravel = travelRepository.save(travel);

        return travelMapper.toDTO(updatedTravel);
    }

    public List<TravelDTO> findMatchingTravels(String destination, LocalDate startDate, LocalDate endDate) {
        return travelRepository.findMatchingTravels(destination, startDate, endDate).stream()
                .map(travelMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TravelDTO updateTravelStatus(Long travelId, TravelStatus status) {
        Travel travel = travelRepository.findById(travelId)
                .orElseThrow(() -> new RuntimeException("Travel not found with id: " + travelId));

        travel.setStatus(status);
        Travel updatedTravel = travelRepository.save(travel);

        return travelMapper.toDTO(updatedTravel);
    }

    public void deleteTravel(Long id) {
        if (!travelRepository.existsById(id)) {
            throw new RuntimeException("Travel not found with id: " + id);
        }
        travelRepository.deleteById(id);
    }
}
