package com.esprit.voyagesaffaires.travel.repository;

import com.esprit.voyagesaffaires.travel.enums.ParticipantStatus;
import com.esprit.voyagesaffaires.travel.model.TravelParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TravelParticipantRepository extends JpaRepository<TravelParticipant, Long> {
    
    List<TravelParticipant> findByTravelId(Long travelId);
    
    List<TravelParticipant> findByParticipantUsername(String participantUsername);
    
    List<TravelParticipant> findByStatus(ParticipantStatus status);
    
    Optional<TravelParticipant> findByTravelIdAndParticipantUsername(Long travelId, String participantUsername);
    
    @Query("SELECT tp FROM TravelParticipant tp WHERE tp.travel.id = :travelId AND tp.status = :status")
    List<TravelParticipant> findByTravelIdAndStatus(@Param("travelId") Long travelId, @Param("status") ParticipantStatus status);
    
    @Query("SELECT COUNT(tp) FROM TravelParticipant tp WHERE tp.travel.id = :travelId AND tp.status = 'CONFIRMED'")
    Long countConfirmedParticipants(@Param("travelId") Long travelId);
}
