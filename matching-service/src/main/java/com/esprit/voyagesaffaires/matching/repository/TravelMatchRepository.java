package com.esprit.voyagesaffaires.matching.repository;

import com.esprit.voyagesaffaires.matching.model.TravelMatch;
import com.esprit.voyagesaffaires.travel.enums.MatchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TravelMatchRepository extends JpaRepository<TravelMatch, Long> {
    
    // Find matches by travel ID
    List<TravelMatch> findByTravelId(Long travelId);
    
    // Find matches by matched travel ID
    List<TravelMatch> findByMatchedTravelId(Long matchedTravelId);
    
    // Find matches by status
    List<TravelMatch> findByStatus(MatchStatus status);
    
    // Find matches by travel ID and status
    List<TravelMatch> findByTravelIdAndStatus(Long travelId, MatchStatus status);
    
    // Find matches by matched travel ID and status
    List<TravelMatch> findByMatchedTravelIdAndStatus(Long matchedTravelId, MatchStatus status);
    
    // Find pending matches for a travel
    List<TravelMatch> findByTravelIdAndStatusOrderByMatchScoreDesc(Long travelId, MatchStatus status);
    
    // Find matches proposed by a user
    List<TravelMatch> findByProposedBy(String proposedBy);
    
    // Find matches with score above threshold
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.matchScore >= :minScore ORDER BY tm.matchScore DESC")
    List<TravelMatch> findByMatchScoreGreaterThanEqual(@Param("minScore") Double minScore);
    
    // Find matches between two specific travels
    @Query("SELECT tm FROM TravelMatch tm WHERE " +
           "(tm.travelId = :travelId1 AND tm.matchedTravelId = :travelId2) OR " +
           "(tm.travelId = :travelId2 AND tm.matchedTravelId = :travelId1)")
    List<TravelMatch> findMatchesBetweenTravels(@Param("travelId1") Long travelId1, @Param("travelId2") Long travelId2);
    
    // Find expired matches
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.status = 'PENDING' AND tm.createdAt < :expiryDate")
    List<TravelMatch> findExpiredMatches(@Param("expiryDate") LocalDateTime expiryDate);
    
    // Count matches by status
    long countByStatus(MatchStatus status);
    
    // Count matches for a travel
    long countByTravelId(Long travelId);
    
    // Count matches for a travel by status
    long countByTravelIdAndStatus(Long travelId, MatchStatus status);
    
    // Find best matches for a travel (highest scores)
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.travelId = :travelId " +
           "ORDER BY tm.matchScore DESC")
    List<TravelMatch> findBestMatchesForTravel(@Param("travelId") Long travelId);
    
    // Find matches created after a specific date
    List<TravelMatch> findByCreatedAtAfter(LocalDateTime date);
    
    // Find matches by criteria
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.matchCriteria LIKE %:criteria%")
    List<TravelMatch> findByMatchCriteriaContaining(@Param("criteria") String criteria);
    
    // Find matches with response notes
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.responseNotes IS NOT NULL AND tm.responseNotes != ''")
    List<TravelMatch> findMatchesWithResponseNotes();
    
    // Find matches that need response (pending for more than X days)
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.status = 'PENDING' AND tm.createdAt < :cutoffDate")
    List<TravelMatch> findMatchesNeedingResponse(@Param("cutoffDate") LocalDateTime cutoffDate);
    
    // Find mutual matches (both travels have accepted each other)
    @Query("SELECT tm1 FROM TravelMatch tm1 WHERE tm1.status = 'ACCEPTED' AND EXISTS " +
           "(SELECT tm2 FROM TravelMatch tm2 WHERE tm2.travelId = tm1.matchedTravelId " +
           "AND tm2.matchedTravelId = tm1.travelId AND tm2.status = 'ACCEPTED')")
    List<TravelMatch> findMutualMatches();
    
    // Find matches by date range
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.createdAt BETWEEN :startDate AND :endDate")
    List<TravelMatch> findByCreatedAtBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    // Find matches with specific score range
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.matchScore BETWEEN :minScore AND :maxScore")
    List<TravelMatch> findByMatchScoreBetween(@Param("minScore") Double minScore, @Param("maxScore") Double maxScore);
    
    // Find matches that were responded to recently
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.respondedAt IS NOT NULL AND tm.respondedAt >= :since")
    List<TravelMatch> findRecentlyRespondedMatches(@Param("since") LocalDateTime since);
    
    // Find matches by multiple statuses
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.status IN :statuses")
    List<TravelMatch> findByStatusIn(@Param("statuses") List<MatchStatus> statuses);
    
    // Find matches for multiple travels
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.travelId IN :travelIds")
    List<TravelMatch> findByTravelIdIn(@Param("travelIds") List<Long> travelIds);
    
    // Find matches with highest scores overall
    @Query("SELECT tm FROM TravelMatch tm ORDER BY tm.matchScore DESC")
    List<TravelMatch> findTopMatches();
    
    // Find matches by proposed by and status
    List<TravelMatch> findByProposedByAndStatus(String proposedBy, MatchStatus status);
    
    // Find matches that have been pending for too long
    @Query("SELECT tm FROM TravelMatch tm WHERE tm.status = 'PENDING' AND tm.createdAt < :thresholdDate")
    List<TravelMatch> findStalePendingMatches(@Param("thresholdDate") LocalDateTime thresholdDate);
}
