package com.esprit.voyagesaffaires.entreprise.model;

import com.esprit.voyagesaffaires.entreprise.enums.EntrepriseStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "entreprises")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Entreprise extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "business_domain")
    private String businessDomain;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "country")
    private String country;

    @Column(name = "postal_code")
    private String postalCode;

    @Column(name = "website")
    private String website;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "siret_number")
    private String siretNumber;

    @Column(name = "employee_count")
    private Integer employeeCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntrepriseStatus status = EntrepriseStatus.PENDING_VERIFICATION;

    @Column(name = "is_verified")
    private Boolean isVerified = false;

    @Column(name = "logo_url")
    private String logoUrl;
}
