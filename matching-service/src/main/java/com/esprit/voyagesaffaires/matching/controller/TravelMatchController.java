package com.esprit.voyagesaffaires.matching.controller;

import com.esprit.voyagesaffaires.matching.dto.*;
import com.esprit.voyagesaffaires.matching.service.MatchingAlgorithmService;
import com.esprit.voyagesaffaires.travel.enums.MatchStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matching")
@Tag(name = "Travel Matching", description = "API de matching des voyages")
@CrossOrigin(origins = "*")
public class TravelMatchController {

    @Autowired
    private MatchingAlgorithmService matchingAlgorithmService;

    @PostMapping("/travels/{travelId}/find-matches")
    @Operation(summary = "Trouver des voyages compatibles pour un voyage donné")
    public ResponseEntity<List<TravelMatchDTO>> findMatchingTravels(
            @PathVariable Long travelId) {
        List<TravelMatchDTO> matches = matchingAlgorithmService.findMatchingTravels(travelId);
        return ResponseEntity.ok(matches);
    }

    @GetMapping("/travels/{travelId}/matches")
    @Operation(summary = "Obtenir tous les matches d'un voyage")
    public ResponseEntity<List<TravelMatchDTO>> getTravelMatches(
            @PathVariable Long travelId,
            @Parameter(description = "Statut du match") @RequestParam(required = false) MatchStatus status) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/matches/{matchId}/accept")
    @Operation(summary = "Accepter un match")
    public ResponseEntity<TravelMatchDTO> acceptMatch(
            @PathVariable Long matchId,
            @Parameter(description = "Nom d'utilisateur") @RequestParam String username) {
        TravelMatchDTO match = matchingAlgorithmService.acceptMatch(matchId, username);
        return ResponseEntity.ok(match);
    }

    @PostMapping("/matches/{matchId}/reject")
    @Operation(summary = "Rejeter un match")
    public ResponseEntity<TravelMatchDTO> rejectMatch(
            @PathVariable Long matchId,
            @Parameter(description = "Nom d'utilisateur") @RequestParam String username,
            @Parameter(description = "Raison du rejet") @RequestParam(required = false) String reason) {
        TravelMatchDTO match = matchingAlgorithmService.rejectMatch(matchId, username, reason);
        return ResponseEntity.ok(match);
    }

    @GetMapping("/statistics")
    @Operation(summary = "Obtenir les statistiques de matching")
    public ResponseEntity<MatchingStatisticsDTO> getMatchingStatistics() {
        MatchingStatisticsDTO statistics = matchingAlgorithmService.getMatchingStatistics();
        return ResponseEntity.ok(statistics);
    }

    @PostMapping("/cleanup")
    @Operation(summary = "Nettoyer les matches expirés")
    public ResponseEntity<Void> cleanupExpiredMatches() {
        matchingAlgorithmService.cleanupExpiredMatches();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/matches/pending")
    @Operation(summary = "Obtenir tous les matches en attente")
    public ResponseEntity<List<TravelMatchDTO>> getPendingMatches() {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/matches/accepted")
    @Operation(summary = "Obtenir tous les matches acceptés")
    public ResponseEntity<List<TravelMatchDTO>> getAcceptedMatches() {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/matches/rejected")
    @Operation(summary = "Obtenir tous les matches rejetés")
    public ResponseEntity<List<TravelMatchDTO>> getRejectedMatches() {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/matches/{matchId}")
    @Operation(summary = "Obtenir un match par ID")
    public ResponseEntity<TravelMatchDTO> getMatchById(@PathVariable Long matchId) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(new TravelMatchDTO());
    }

    @DeleteMapping("/matches/{matchId}")
    @Operation(summary = "Supprimer un match")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long matchId) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/matches/{matchId}/cancel")
    @Operation(summary = "Annuler un match")
    public ResponseEntity<TravelMatchDTO> cancelMatch(
            @PathVariable Long matchId,
            @Parameter(description = "Nom d'utilisateur") @RequestParam String username) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(new TravelMatchDTO());
    }

    @GetMapping("/travels/{travelId}/best-matches")
    @Operation(summary = "Obtenir les meilleurs matches pour un voyage")
    public ResponseEntity<List<TravelMatchDTO>> getBestMatchesForTravel(@PathVariable Long travelId) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/travels/{travelId}/mutual-matches")
    @Operation(summary = "Obtenir les matches mutuels pour un voyage")
    public ResponseEntity<List<TravelMatchDTO>> getMutualMatchesForTravel(@PathVariable Long travelId) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/travels/{travelId}/refresh-matches")
    @Operation(summary = "Actualiser les matches pour un voyage")
    public ResponseEntity<List<TravelMatchDTO>> refreshMatchesForTravel(@PathVariable Long travelId) {
        List<TravelMatchDTO> matches = matchingAlgorithmService.findMatchingTravels(travelId);
        return ResponseEntity.ok(matches);
    }

    @GetMapping("/matches/recent")
    @Operation(summary = "Obtenir les matches récents")
    public ResponseEntity<List<TravelMatchDTO>> getRecentMatches(
            @Parameter(description = "Nombre de matches") @RequestParam(defaultValue = "10") int limit) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @GetMapping("/matches/expired")
    @Operation(summary = "Obtenir les matches expirés")
    public ResponseEntity<List<TravelMatchDTO>> getExpiredMatches() {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/matches/bulk-accept")
    @Operation(summary = "Accepter plusieurs matches en lot")
    public ResponseEntity<List<TravelMatchDTO>> bulkAcceptMatches(
            @Valid @RequestBody BulkMatchActionDTO bulkAction) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }

    @PostMapping("/matches/bulk-reject")
    @Operation(summary = "Rejeter plusieurs matches en lot")
    public ResponseEntity<List<TravelMatchDTO>> bulkRejectMatches(
            @Valid @RequestBody BulkMatchActionDTO bulkAction) {
        // Cette méthode nécessiterait l'implémentation dans le service
        return ResponseEntity.ok(List.of());
    }
}
