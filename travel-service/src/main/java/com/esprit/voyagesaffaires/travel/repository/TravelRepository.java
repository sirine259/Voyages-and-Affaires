package com.esprit.voyagesaffaires.travel.repository;

import com.esprit.voyagesaffaires.travel.enums.TravelStatus;
import com.esprit.voyagesaffaires.travel.enums.TravelType;
import com.esprit.voyagesaffaires.travel.model.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TravelRepository extends JpaRepository<Travel, Long> {
    
    List<Travel> findByStatus(TravelStatus status);
    
    List<Travel> findByTravelerUsername(String travelerUsername);
    
    List<Travel> findByDestinationContainingIgnoreCase(String destination);
    
    List<Travel> findByType(TravelType type);
    
    List<Travel> findByBusinessDomainContainingIgnoreCase(String businessDomain);
    
    List<Travel> findByEntrepriseId(Long entrepriseId);
    
    @Query("SELECT t FROM Travel t WHERE t.startDate >= :startDate AND t.endDate <= :endDate")
    List<Travel> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT t FROM Travel t WHERE t.status = :status AND t.currentParticipants < t.maxParticipants")
    List<Travel> findAvailableTravels(@Param("status") TravelStatus status);
    
    @Query("SELECT t FROM Travel t JOIN t.participants p WHERE p.participantUsername = :username")
    List<Travel> findTravelsByParticipant(@Param("username") String username);
    
    @Query("SELECT t FROM Travel t WHERE t.destination = :destination AND t.startDate BETWEEN :startDate AND :endDate AND t.status = 'OPEN'")
    List<Travel> findMatchingTravels(@Param("destination") String destination, 
                                   @Param("startDate") LocalDate startDate, 
                                   @Param("endDate") LocalDate endDate);
}
