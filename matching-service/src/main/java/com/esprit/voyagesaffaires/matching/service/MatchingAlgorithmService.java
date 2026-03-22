package com.esprit.voyagesaffaires.matching.service;

import com.esprit.voyagesaffaires.matching.dto.*;
import com.esprit.voyagesaffaires.matching.model.TravelMatch;
import com.esprit.voyagesaffaires.matching.repository.TravelMatchRepository;
import com.esprit.voyagesaffaires.travel.enums.MatchStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class MatchingAlgorithmService {

    @Autowired
    private TravelMatchRepository travelMatchRepository;

    @Autowired
    private TravelServiceClient travelServiceClient;

    // Configuration des poids pour l'algorithme de matching
    private static final double DESTINATION_WEIGHT = 0.3;
    private static final double DATE_WEIGHT = 0.25;
    private static final double BUSINESS_DOMAIN_WEIGHT = 0.2;
    private static final double TRAVEL_TYPE_WEIGHT = 0.15;
    private static final double PARTICIPANTS_WEIGHT = 0.1;

    /**
     * Trouver des voyages compatibles pour un voyage donné
     */
    public List<TravelMatchDTO> findMatchingTravels(Long travelId) {
        // Récupérer le voyage source
        SimpleTravelDTO sourceTravel = travelServiceClient.getTravelById(travelId);
        if (sourceTravel == null) {
            throw new RuntimeException("Travel not found with id: " + travelId);
        }

        // Récupérer tous les voyages disponibles
        List<SimpleTravelDTO> allTravels = travelServiceClient.getAllAvailableTravels();
        
        // Filtrer les voyages compatibles
        List<TravelMatchDTO> matches = allTravels.stream()
            .filter(travel -> !travel.getId().equals(travelId)) // Exclure le voyage source
            .filter(travel -> isTravelCompatible(sourceTravel, travel)) // Filtrer les incompatibles
            .map(travel -> calculateMatch(sourceTravel, travel)) // Calculer le score de compatibilité
            .filter(match -> match.getMatchScore() >= 0.5) // Seuil minimum de compatibilité
            .sorted((m1, m2) -> Double.compare(m2.getMatchScore(), m1.getMatchScore())) // Trier par score
            .limit(10) // Limiter à 10 meilleurs matches
            .collect(Collectors.toList());

        // Sauvegarder les matches en base
        saveMatches(travelId, matches);

        return matches;
    }

    /**
     * Vérifier si deux voyages sont compatibles
     */
    private boolean isTravelCompatible(SimpleTravelDTO source, SimpleTravelDTO target) {
        // Vérifier les dates (chevauchement)
        if (!hasDateOverlap(source, target)) {
            return false;
        }

        // Vérifier la capacité
        if (target.getCurrentParticipants() >= target.getMaxParticipants()) {
            return false;
        }

        // Vérifier le statut
        if (!"OPEN".equals(target.getStatus())) {
            return false;
        }

        return true;
    }

    /**
     * Vérifier le chevauchement des dates
     */
    private boolean hasDateOverlap(SimpleTravelDTO source, SimpleTravelDTO target) {
        LocalDate sourceStart = LocalDate.parse(source.getStartDate());
        LocalDate sourceEnd = LocalDate.parse(source.getEndDate());
        LocalDate targetStart = LocalDate.parse(target.getStartDate());
        LocalDate targetEnd = LocalDate.parse(target.getEndDate());

        return sourceStart.isBefore(targetEnd) && targetStart.isBefore(sourceEnd);
    }

    /**
     * Calculer le score de compatibilité entre deux voyages
     */
    private TravelMatchDTO calculateMatch(SimpleTravelDTO source, SimpleTravelDTO target) {
        double score = 0.0;
        List<String> criteria = new ArrayList<>();

        // Score destination (30%)
        double destinationScore = calculateDestinationScore(source.getDestination(), target.getDestination());
        score += destinationScore * DESTINATION_WEIGHT;
        if (destinationScore > 0.8) {
            criteria.add("Destination similaire");
        }

        // Score dates (25%)
        double dateScore = calculateDateScore(source, target);
        score += dateScore * DATE_WEIGHT;
        if (dateScore > 0.8) {
            criteria.add("Dates compatibles");
        }

        // Score domaine d'affaires (20%)
        double businessScore = calculateBusinessDomainScore(source.getBusinessDomain(), target.getBusinessDomain());
        score += businessScore * BUSINESS_DOMAIN_WEIGHT;
        if (businessScore > 0.8) {
            criteria.add("Domaine d'affaires similaire");
        }

        // Score type de voyage (15%)
        double typeScore = calculateTravelTypeScore(source.getType(), target.getType());
        score += typeScore * TRAVEL_TYPE_WEIGHT;
        if (typeScore > 0.8) {
            criteria.add("Type de voyage similaire");
        }

        // Score participants (10%)
        double participantsScore = calculateParticipantsScore(source, target);
        score += participantsScore * PARTICIPANTS_WEIGHT;
        if (participantsScore > 0.8) {
            criteria.add("Nombre de participants compatible");
        }

        TravelMatchDTO match = new TravelMatchDTO();
        match.setTravelId(source.getId());
        match.setMatchedTravelId(target.getId());
        match.setMatchScore(Math.round(score * 100.0) / 100.0); // Arrondir à 2 décimales
        match.setStatus(MatchStatus.PENDING);
        match.setMatchCriteria(String.join(", ", criteria));

        return match;
    }

    /**
     * Calculer le score de compatibilité des destinations
     */
    private double calculateDestinationScore(String sourceDestination, String targetDestination) {
        if (sourceDestination == null || targetDestination == null) {
            return 0.0;
        }

        String source = sourceDestination.toLowerCase().trim();
        String target = targetDestination.toLowerCase().trim();

        // Correspondance exacte
        if (source.equals(target)) {
            return 1.0;
        }

        // Correspondance partielle (même ville, même pays)
        if (source.contains(target) || target.contains(source)) {
            return 0.8;
        }

        // Même pays (logique simplifiée)
        String[] sourceParts = source.split(",");
        String[] targetParts = target.split(",");
        
        if (sourceParts.length > 1 && targetParts.length > 1) {
            String sourceCountry = sourceParts[sourceParts.length - 1].trim();
            String targetCountry = targetParts[targetParts.length - 1].trim();
            if (sourceCountry.equals(targetCountry)) {
                return 0.6;
            }
        }

        return 0.0;
    }

    /**
     * Calculer le score de compatibilité des dates
     */
    private double calculateDateScore(SimpleTravelDTO source, SimpleTravelDTO target) {
        LocalDate sourceStart = LocalDate.parse(source.getStartDate());
        LocalDate sourceEnd = LocalDate.parse(source.getEndDate());
        LocalDate targetStart = LocalDate.parse(target.getStartDate());
        LocalDate targetEnd = LocalDate.parse(target.getEndDate());

        // Calculer le chevauchement
        LocalDate overlapStart = sourceStart.isAfter(targetStart) ? sourceStart : targetStart;
        LocalDate overlapEnd = sourceEnd.isBefore(targetEnd) ? sourceEnd : targetEnd;

        if (overlapStart.isAfter(overlapEnd)) {
            return 0.0; // Pas de chevauchement
        }

        long overlapDays = ChronoUnit.DAYS.between(overlapStart, overlapEnd) + 1;
        long sourceDays = ChronoUnit.DAYS.between(sourceStart, sourceEnd) + 1;
        long targetDays = ChronoUnit.DAYS.between(targetStart, targetEnd) + 1;

        // Score basé sur le pourcentage de chevauchement
        double overlapRatio = (double) overlapDays / Math.min(sourceDays, targetDays);
        return Math.min(overlapRatio, 1.0);
    }

    /**
     * Calculer le score de compatibilité du domaine d'affaires
     */
    private double calculateBusinessDomainScore(String sourceDomain, String targetDomain) {
        if (sourceDomain == null || targetDomain == null) {
            return 0.5; // Score neutre si non spécifié
        }

        String source = sourceDomain.toLowerCase().trim();
        String target = targetDomain.toLowerCase().trim();

        if (source.equals(target)) {
            return 1.0;
        }

        // Logique de similarité simplifiée
        if (source.contains(target) || target.contains(source)) {
            return 0.8;
        }

        return 0.0;
    }

    /**
     * Calculer le score de compatibilité du type de voyage
     */
    private double calculateTravelTypeScore(String sourceType, String targetType) {
        if (sourceType == null || targetType == null) {
            return 0.5;
        }

        if (sourceType.equals(targetType)) {
            return 1.0;
        }

        // Types compatibles
        Set<String> businessTypes = Set.of("BUSINESS", "CONFERENCE", "SEMINAR", "TRAINING", "COMPANY_VISIT");
        Set<String> leisureTypes = Set.of("LEISURE");

        boolean sourceIsBusiness = businessTypes.contains(sourceType);
        boolean targetIsBusiness = businessTypes.contains(targetType);
        boolean sourceIsLeisure = leisureTypes.contains(sourceType);
        boolean targetIsLeisure = leisureTypes.contains(targetType);

        if ((sourceIsBusiness && targetIsBusiness) || (sourceIsLeisure && targetIsLeisure)) {
            return 0.8;
        }

        return 0.0;
    }

    /**
     * Calculer le score de compatibilité du nombre de participants
     */
    private double calculateParticipantsScore(SimpleTravelDTO source, SimpleTravelDTO target) {
        int sourceCurrent = source.getCurrentParticipants() != null ? source.getCurrentParticipants() : 0;
        int targetCurrent = target.getCurrentParticipants() != null ? target.getCurrentParticipants() : 0;
        int targetMax = target.getMaxParticipants() != null ? target.getMaxParticipants() : 10;

        // Vérifier si il y a de la place
        if (targetCurrent >= targetMax) {
            return 0.0;
        }

        // Score basé sur la capacité restante
        int remainingCapacity = targetMax - targetCurrent;
        double capacityRatio = (double) remainingCapacity / targetMax;
        
        return Math.min(capacityRatio * 2, 1.0); // Multiplier par 2 pour favoriser les voyages avec plus de place
    }

    /**
     * Sauvegarder les matches en base de données
     */
    private void saveMatches(Long travelId, List<TravelMatchDTO> matches) {
        for (TravelMatchDTO matchDTO : matches) {
            // Vérifier si le match existe déjà
            List<TravelMatch> existingMatches = travelMatchRepository.findMatchesBetweenTravels(
                travelId, matchDTO.getMatchedTravelId());
            
            if (existingMatches.isEmpty()) {
        TravelMatch match = new TravelMatch();
        match.setTravelId(matchDTO.getTravelId());
        match.setMatchedTravelId(matchDTO.getMatchedTravelId());
        match.setMatchScore(matchDTO.getMatchScore());
        match.setStatus(matchDTO.getStatus());
        match.setMatchCriteria(matchDTO.getMatchCriteria());
                
                travelMatchRepository.save(match);
            }
        }
    }

    /**
     * Accepter un match
     */
    public TravelMatchDTO acceptMatch(Long matchId, String username) {
        TravelMatch match = travelMatchRepository.findById(matchId)
            .orElseThrow(() -> new RuntimeException("Match not found with id: " + matchId));
        
        match.setStatus(MatchStatus.ACCEPTED);
        match.setRespondedAt(LocalDateTime.now());
        match.setProposedBy(username);
        
        TravelMatch savedMatch = travelMatchRepository.save(match);
        return convertToDTO(savedMatch);
    }

    /**
     * Rejeter un match
     */
    public TravelMatchDTO rejectMatch(Long matchId, String username, String reason) {
        TravelMatch match = travelMatchRepository.findById(matchId)
            .orElseThrow(() -> new RuntimeException("Match not found with id: " + matchId));
        
        match.setStatus(MatchStatus.REJECTED);
        match.setRespondedAt(LocalDateTime.now());
        match.setProposedBy(username);
        match.setResponseNotes(reason);
        
        TravelMatch savedMatch = travelMatchRepository.save(match);
        return convertToDTO(savedMatch);
    }

    /**
     * Obtenir les statistiques de matching
     */
    public MatchingStatisticsDTO getMatchingStatistics() {
        long totalMatches = travelMatchRepository.count();
        long pendingMatches = travelMatchRepository.countByStatus(MatchStatus.PENDING);
        long acceptedMatches = travelMatchRepository.countByStatus(MatchStatus.ACCEPTED);
        long rejectedMatches = travelMatchRepository.countByStatus(MatchStatus.REJECTED);
        
        return new MatchingStatisticsDTO(totalMatches, pendingMatches, acceptedMatches, rejectedMatches);
    }

    /**
     * Nettoyer les matches expirés
     */
    public void cleanupExpiredMatches() {
        LocalDateTime expiryDate = LocalDateTime.now().minusDays(7); // 7 jours d'expiration
        List<TravelMatch> expiredMatches = travelMatchRepository.findExpiredMatches(expiryDate);
        
        for (TravelMatch match : expiredMatches) {
            match.setStatus(MatchStatus.EXPIRED);
            travelMatchRepository.save(match);
        }
    }

    /**
     * Convertir TravelMatch en DTO
     */
    private TravelMatchDTO convertToDTO(TravelMatch match) {
        TravelMatchDTO dto = new TravelMatchDTO();
        dto.setId(match.getId());
        dto.setTravelId(match.getTravelId());
        dto.setMatchedTravelId(match.getMatchedTravelId());
        dto.setMatchScore(match.getMatchScore());
        dto.setStatus(match.getStatus());
        dto.setMatchCriteria(match.getMatchCriteria());
        dto.setProposedBy(match.getProposedBy());
        dto.setRespondedAt(match.getRespondedAt());
        dto.setResponseNotes(match.getResponseNotes());
        return dto;
    }
}
