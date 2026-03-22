package com.esprit.voyagesaffaires.entreprise.mapper;

import com.esprit.voyagesaffaires.entreprise.dto.EntrepriseDTO;
import com.esprit.voyagesaffaires.entreprise.model.Entreprise;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class EntrepriseMapper {

    public EntrepriseDTO toDTO(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }

        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(entreprise.getId());
        dto.setName(entreprise.getName());
        dto.setEmail(entreprise.getEmail());
        dto.setBusinessDomain(entreprise.getBusinessDomain());
        dto.setPhoneNumber(entreprise.getPhoneNumber());
        dto.setAddress(entreprise.getAddress());
        dto.setCity(entreprise.getCity());
        dto.setCountry(entreprise.getCountry());
        dto.setPostalCode(entreprise.getPostalCode());
        dto.setWebsite(entreprise.getWebsite());
        dto.setDescription(entreprise.getDescription());
        dto.setSiretNumber(entreprise.getSiretNumber());
        dto.setEmployeeCount(entreprise.getEmployeeCount());
        dto.setStatus(entreprise.getStatus());
        dto.setIsVerified(entreprise.getIsVerified());
        dto.setLogoUrl(entreprise.getLogoUrl());
        dto.setCreatedAt(entreprise.getCreatedAt());
        dto.setUpdatedAt(entreprise.getUpdatedAt());
        
        // Initialize empty list for employee usernames (will be populated by user-service if needed)
        dto.setEmployeeUsernames(new ArrayList<>());

        return dto;
    }
}
