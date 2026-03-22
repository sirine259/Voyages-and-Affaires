package com.esprit.voyagesaffaires.entreprise.service;

import com.esprit.voyagesaffaires.entreprise.dto.CreateEntrepriseRequest;
import com.esprit.voyagesaffaires.entreprise.dto.EntrepriseDTO;
import com.esprit.voyagesaffaires.entreprise.enums.EntrepriseStatus;
import com.esprit.voyagesaffaires.entreprise.mapper.EntrepriseMapper;
import com.esprit.voyagesaffaires.entreprise.model.Entreprise;
import com.esprit.voyagesaffaires.entreprise.repository.EntrepriseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;
    private final EntrepriseMapper entrepriseMapper;
    private final PasswordEncoder passwordEncoder;

    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseRepository.findAll().stream()
                .map(entrepriseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EntrepriseDTO getEntrepriseById(Long id) {
        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise not found with id: " + id));
        return entrepriseMapper.toDTO(entreprise);
    }

    public EntrepriseDTO createEntreprise(CreateEntrepriseRequest request) {
        if (entrepriseRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists: " + request.getEmail());
        }

        Entreprise entreprise = new Entreprise();
        entreprise.setName(request.getName());
        entreprise.setEmail(request.getEmail());
        entreprise.setPassword(passwordEncoder.encode(request.getPassword()));
        entreprise.setBusinessDomain(request.getBusinessDomain());
        entreprise.setPhoneNumber(request.getPhoneNumber());
        entreprise.setAddress(request.getAddress());
        entreprise.setCity(request.getCity());
        entreprise.setCountry(request.getCountry());
        entreprise.setPostalCode(request.getPostalCode());
        entreprise.setWebsite(request.getWebsite());
        entreprise.setDescription(request.getDescription());
        entreprise.setSiretNumber(request.getSiretNumber());
        entreprise.setEmployeeCount(request.getEmployeeCount());
        entreprise.setLogoUrl(request.getLogoUrl());
        entreprise.setStatus(EntrepriseStatus.PENDING_VERIFICATION);
        entreprise.setIsVerified(false);

        Entreprise savedEntreprise = entrepriseRepository.save(entreprise);
        return entrepriseMapper.toDTO(savedEntreprise);
    }

    public List<EntrepriseDTO> getEntreprisesByStatus(EntrepriseStatus status) {
        return entrepriseRepository.findByStatus(status).stream()
                .map(entrepriseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EntrepriseDTO> searchEntreprisesByBusinessDomain(String businessDomain) {
        return entrepriseRepository.findByBusinessDomainContainingIgnoreCase(businessDomain).stream()
                .map(entrepriseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EntrepriseDTO> searchEntreprisesByName(String name) {
        return entrepriseRepository.findByNameContainingIgnoreCase(name).stream()
                .map(entrepriseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EntrepriseDTO> getEntreprisesByCity(String city) {
        return entrepriseRepository.findByCity(city).stream()
                .map(entrepriseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<EntrepriseDTO> getActiveVerifiedEntreprises() {
        return entrepriseRepository.findActiveVerifiedEntreprises().stream()
                .map(entrepriseMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EntrepriseDTO updateEntreprise(Long id, EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise not found with id: " + id));

        entreprise.setName(entrepriseDTO.getName());
        entreprise.setBusinessDomain(entrepriseDTO.getBusinessDomain());
        entreprise.setPhoneNumber(entrepriseDTO.getPhoneNumber());
        entreprise.setAddress(entrepriseDTO.getAddress());
        entreprise.setCity(entrepriseDTO.getCity());
        entreprise.setCountry(entrepriseDTO.getCountry());
        entreprise.setPostalCode(entrepriseDTO.getPostalCode());
        entreprise.setWebsite(entrepriseDTO.getWebsite());
        entreprise.setDescription(entrepriseDTO.getDescription());
        entreprise.setEmployeeCount(entrepriseDTO.getEmployeeCount());
        entreprise.setLogoUrl(entrepriseDTO.getLogoUrl());

        Entreprise savedEntreprise = entrepriseRepository.save(entreprise);
        return entrepriseMapper.toDTO(savedEntreprise);
    }

    public EntrepriseDTO updateEntrepriseStatus(Long id, EntrepriseStatus status) {
        Entreprise entreprise = entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise not found with id: " + id));

        entreprise.setStatus(status);
        if (status == EntrepriseStatus.ACTIVE) {
            entreprise.setIsVerified(true);
        }

        Entreprise savedEntreprise = entrepriseRepository.save(entreprise);
        return entrepriseMapper.toDTO(savedEntreprise);
    }

    public void deleteEntreprise(Long id) {
        if (!entrepriseRepository.existsById(id)) {
            throw new RuntimeException("Entreprise not found with id: " + id);
        }
        entrepriseRepository.deleteById(id);
    }
}
