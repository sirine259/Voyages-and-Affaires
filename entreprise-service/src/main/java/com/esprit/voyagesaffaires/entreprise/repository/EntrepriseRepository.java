package com.esprit.voyagesaffaires.entreprise.repository;

import com.esprit.voyagesaffaires.entreprise.enums.EntrepriseStatus;
import com.esprit.voyagesaffaires.entreprise.model.Entreprise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
    
    Optional<Entreprise> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<Entreprise> findByStatus(EntrepriseStatus status);
    
    List<Entreprise> findByBusinessDomainContainingIgnoreCase(String businessDomain);
    
    List<Entreprise> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT e FROM Entreprise e WHERE e.city = :city")
    List<Entreprise> findByCity(@Param("city") String city);
    
    @Query("SELECT e FROM Entreprise e WHERE e.country = :country")
    List<Entreprise> findByCountry(@Param("country") String country);
    
    @Query("SELECT e FROM Entreprise e WHERE e.isVerified = true AND e.status = 'ACTIVE'")
    List<Entreprise> findActiveVerifiedEntreprises();
}
