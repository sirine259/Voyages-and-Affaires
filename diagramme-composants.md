# Diagramme de Composants - Projet Voyages & Affaires

## Architecture Générale

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                           COUCHE PRÉSENTATION                                   │
├─────────────────────────────────────────────────────────────────────────────────┤
│  CompanyController    │  UserController     │  TravelController                 │
│  InvitationController │  ForumController    │  TravelMatchController            │
└─────────────────────────────────────────────────────────────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                            COUCHE MÉTIER                                        │
├─────────────────────────────────────────────────────────────────────────────────┤
│  CompanyService       │  UserService        │  TravelService                    │
│  InvitationService    │  ForumService       │  MatchingAlgorithmService         │
└─────────────────────────────────────────────────────────────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                          COUCHE PERSISTANCE                                     │
├─────────────────────────────────────────────────────────────────────────────────┤
│  CompanyRepository    │  UserRepository     │  TravelRepository                 │
│  InvitationRepository │  ForumPostRepository│  TravelMatchRepository            │
│  ForumReactionRepo    │  TravelParticipantRepository                           │
└─────────────────────────────────────────────────────────────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                           BASE DE DONNÉES                                       │
│                              (JPA/Hibernate)                                   │
└─────────────────────────────────────────────────────────────────────────────────┘
```

## Modèle de Données Détaillé

### Entités Principales

```
┌─────────────────┐    1:N    ┌─────────────────┐    1:N    ┌─────────────────┐
│     Company     │◄──────────│      User       │◄──────────│     Travel      │
├─────────────────┤           ├─────────────────┤           ├─────────────────┤
│ + id: Long      │           │ + id: Long      │           │ + id: Long      │
│ + name: String  │           │ + username      │           │ + title: String │
│ + email: String │           │ + email: String │           │ + destination   │
│ + password      │           │ + password      │           │ + startDate     │
│ + businessDomain│           │ + firstName     │           │ + endDate       │
│ + address       │           │ + lastName      │           │ + maxParticipants│
│ + phoneNumber   │           │ + company_id    │           │ + purpose       │
│ + description   │           │ + position      │           │ + businessDomain│
│ + status        │           │ + phone         │           │ + type: Enum    │
│ + createdAt     │           │ + role: Enum    │           │ + status: Enum  │
│ + updatedAt     │           │ + createdAt     │           │ + estimatedCost │
└─────────────────┘           │ + updatedAt     │           │ + requirements  │
                              └─────────────────┘           │ + user_id       │
                                                            │ + createdAt     │
                                                            │ + updatedAt     │
                                                            └─────────────────┘
```

### Relations et Entités Associatives

```
┌─────────────────┐    1:N    ┌─────────────────┐    N:M    ┌─────────────────┐
│   Invitation    │◄──────────│     Company     │◄──────────│  TravelMatch    │
├─────────────────┤           └─────────────────┘           ├─────────────────┤
│ + id: Long      │                                         │ + id: Long      │
│ + company_id    │                                         │ + travel_id     │
│ + employeeEmail │           ┌─────────────────┐           │ + matchedTravel │
│ + invitationToken│          │ TravelParticipant│          │ + matchScore    │
│ + status: Enum  │          ├─────────────────┤           │ + status: Enum  │
│ + invitedBy     │          │ + id: Long      │           │ + matchCriteria │
│ + expiresAt     │          │ + travel_id     │           │ + proposedBy    │
│ + acceptedAt    │          │ + user_id       │           │ + respondedAt   │
│ + createdAt     │          │ + status: Enum  │           │ + createdAt     │
│ + updatedAt     │          │ + joinedAt      │           │ + updatedAt     │
└─────────────────┘          │ + updatedAt     │           └─────────────────┘
                             └─────────────────┘
```

### Module Forum

```
┌─────────────────┐    1:N    ┌─────────────────┐    1:N    ┌─────────────────┐
│      User       │◄──────────│   ForumPost     │◄──────────│ ForumReaction   │
└─────────────────┘           ├─────────────────┤           ├─────────────────┤
                              │ + id: Long      │           │ + id: Long      │
                              │ + title: String │           │ + forumPost_id  │
                              │ + content: Text │           │ + user_id       │
                              │ + likesCount    │           │ + reactionType  │
                              │ + dislikesCount │           │ + createdAt     │
                              │ + user_id       │           └─────────────────┘
                              │ + createdAt     │
                              │ + updatedAt     │
                              └─────────────────┘
```

## Fonctionnalités par Module

### 🏢 Module Gestion des Entreprises
- **Inscription entreprise** : Création de compte entreprise
- **Authentification** : Connexion sécurisée
- **Gestion des employés** : Invitation et gestion des utilisateurs
- **Profil entreprise** : Mise à jour des informations

### 👥 Module Gestion des Utilisateurs
- **Inscription employé** : Via invitation ou libre
- **Authentification** : Système de rôles (EMPLOYEE, COMPANY_ADMIN, ADMIN)
- **Profil utilisateur** : Gestion des informations personnelles
- **Association entreprise** : Lien avec l'entreprise

### ✈️ Module Gestion des Voyages
- **Création voyage** : Planification avec détails complets
- **Recherche voyages** : Filtres avancés (destination, dates, domaine)
- **Participation** : Système de demande/acceptation
- **Statuts** : OPEN, CLOSED, CANCELLED, COMPLETED

### 🤝 Module Matching Intelligent
- **Algorithme de correspondance** : Score basé sur :
  - Destination (30 points)
  - Compatibilité dates (25 points)
  - Domaine d'activité (20 points)
  - Objectif voyage (15 points)
  - Type voyage (10 points)
- **Seuil minimum** : 60% de compatibilité
- **Gestion des propositions** : Accept/Reject des matches

### 💬 Module Forum
- **Publications** : Partage d'expériences et conseils
- **Interactions** : Système de likes/dislikes
- **Modération** : Gestion du contenu

### 📧 Module Invitations
- **Système de tokens** : Invitations sécurisées
- **Expiration** : Validité limitée (7 jours)
- **Statuts** : PENDING, ACCEPTED, REJECTED, EXPIRED

## Services Métier Détaillés

### 🔍 MatchingAlgorithmService
```java
+ findMatchingTravels(travelId): List<TravelMatch>
+ calculateMatchScore(travel1, travel2): double
+ calculateDateCompatibility(travel1, travel2): double
+ isSameRegion(dest1, dest2): boolean
+ isRelatedBusinessDomain(domain1, domain2): boolean
+ isRelatedPurpose(purpose1, purpose2): boolean
+ acceptMatch(matchId, userId): TravelMatch
+ rejectMatch(matchId, userId): TravelMatch
```

### 🏢 CompanyService
```java
+ createCompany(company): Company
+ authenticateCompany(email, password): boolean
+ getAllCompanies(): List<Company>
+ getActiveCompanies(): List<Company>
+ getCompanyByEmail(email): Optional<Company>
+ searchCompanies(keyword): List<Company>
+ updateCompany(id, details): Company
+ suspendCompany(id): void
+ activateCompany(id): void
+ getEmployeeCount(id): Long
```

## Configuration et Sécurité

### 🔒 SecurityConfig
- Configuration Spring Security
- Gestion des CORS
- Protection des endpoints
- Authentification JWT (à implémenter)

### 🗄️ Base de Données
- **JPA/Hibernate** : ORM pour la persistance
- **Annotations** : @Entity, @Table, @OneToMany, @ManyToOne
- **Validation** : @Valid, @NotBlank, @Email
- **Audit** : @CreationTimestamp, @UpdateTimestamp

## Points d'Extension

### 🚀 Améliorations Possibles
1. **Système de notifications** : Email/SMS pour les matches
2. **Géolocalisation** : API Google Maps pour les destinations
3. **Paiements** : Intégration Stripe/PayPal
4. **Analytics** : Statistiques d'utilisation
5. **Mobile API** : Endpoints optimisés mobile
6. **Chat en temps réel** : WebSocket pour communication
7. **Export données** : PDF/Excel des voyages
8. **Intégration calendrier** : Google Calendar, Outlook

## Technologies Utilisées

- **Backend** : Spring Boot, Spring Data JPA, Spring Security
- **Base de données** : Compatible JPA (MySQL, PostgreSQL, H2)
- **Validation** : Bean Validation (Jakarta)
- **Documentation** : Swagger/OpenAPI (à ajouter)
- **Tests** : JUnit, Mockito (à implémenter)
- **Containerisation** : Docker, Docker Compose
