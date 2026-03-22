package com.esprit.voyagesaffaires.entreprise.controller;

import com.esprit.voyagesaffaires.entreprise.dto.CreateEntrepriseRequest;
import com.esprit.voyagesaffaires.entreprise.dto.EntrepriseDTO;
import com.esprit.voyagesaffaires.entreprise.enums.EntrepriseStatus;
import com.esprit.voyagesaffaires.entreprise.service.EntrepriseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entreprises")
@RequiredArgsConstructor
@Tag(name = "Entreprises", description = "Enterprise management endpoints")
public class EntrepriseController {

    private final EntrepriseService entrepriseService;

    @GetMapping
    @Operation(summary = "Get all entreprises")
    public ResponseEntity<List<EntrepriseDTO>> getAllEntreprises() {
        List<EntrepriseDTO> entreprises = entrepriseService.getAllEntreprises();
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get entreprise by ID")
    public ResponseEntity<EntrepriseDTO> getEntrepriseById(@PathVariable Long id) {
        EntrepriseDTO entreprise = entrepriseService.getEntrepriseById(id);
        return ResponseEntity.ok(entreprise);
    }

    @PostMapping
    @Operation(summary = "Create new entreprise")
    public ResponseEntity<EntrepriseDTO> createEntreprise(@Valid @RequestBody CreateEntrepriseRequest request) {
        EntrepriseDTO entreprise = entrepriseService.createEntreprise(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(entreprise);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get entreprises by status")
    public ResponseEntity<List<EntrepriseDTO>> getEntreprisesByStatus(@PathVariable EntrepriseStatus status) {
        List<EntrepriseDTO> entreprises = entrepriseService.getEntreprisesByStatus(status);
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/search/business-domain")
    @Operation(summary = "Search entreprises by business domain")
    public ResponseEntity<List<EntrepriseDTO>> searchEntreprisesByBusinessDomain(@RequestParam String businessDomain) {
        List<EntrepriseDTO> entreprises = entrepriseService.searchEntreprisesByBusinessDomain(businessDomain);
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/search/name")
    @Operation(summary = "Search entreprises by name")
    public ResponseEntity<List<EntrepriseDTO>> searchEntreprisesByName(@RequestParam String name) {
        List<EntrepriseDTO> entreprises = entrepriseService.searchEntreprisesByName(name);
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/city/{city}")
    @Operation(summary = "Get entreprises by city")
    public ResponseEntity<List<EntrepriseDTO>> getEntreprisesByCity(@PathVariable String city) {
        List<EntrepriseDTO> entreprises = entrepriseService.getEntreprisesByCity(city);
        return ResponseEntity.ok(entreprises);
    }

    @GetMapping("/active-verified")
    @Operation(summary = "Get active and verified entreprises")
    public ResponseEntity<List<EntrepriseDTO>> getActiveVerifiedEntreprises() {
        List<EntrepriseDTO> entreprises = entrepriseService.getActiveVerifiedEntreprises();
        return ResponseEntity.ok(entreprises);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update entreprise")
    public ResponseEntity<EntrepriseDTO> updateEntreprise(@PathVariable Long id, @RequestBody EntrepriseDTO entrepriseDTO) {
        EntrepriseDTO updatedEntreprise = entrepriseService.updateEntreprise(id, entrepriseDTO);
        return ResponseEntity.ok(updatedEntreprise);
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update entreprise status")
    public ResponseEntity<EntrepriseDTO> updateEntrepriseStatus(@PathVariable Long id, @RequestParam EntrepriseStatus status) {
        EntrepriseDTO updatedEntreprise = entrepriseService.updateEntrepriseStatus(id, status);
        return ResponseEntity.ok(updatedEntreprise);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete entreprise")
    public ResponseEntity<Void> deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
        return ResponseEntity.noContent().build();
    }
}
