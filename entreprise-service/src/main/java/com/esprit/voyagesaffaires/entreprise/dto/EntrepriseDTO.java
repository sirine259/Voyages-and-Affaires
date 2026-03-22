package com.esprit.voyagesaffaires.entreprise.dto;

import com.esprit.voyagesaffaires.entreprise.enums.EntrepriseStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntrepriseDTO {
    
    private Long id;
    private String name;
    private String email;
    private String businessDomain;
    private String phoneNumber;
    private String address;
    private String city;
    private String country;
    private String postalCode;
    private String website;
    private String description;
    private String siretNumber;
    private Integer employeeCount;
    private EntrepriseStatus status;
    private Boolean isVerified;
    private String logoUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<String> employeeUsernames;
}
