package com.esprit.voyagesaffaires.forum.dto;

import com.esprit.voyagesaffaires.forum.enums.ReactionType;
import jakarta.validation.constraints.NotNull;

public class CreateReactionDTO {
    
    @NotNull(message = "Le type de réaction est obligatoire")
    private ReactionType reactionType;
    
    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long userId;

    // Constructors
    public CreateReactionDTO() {}

    public CreateReactionDTO(ReactionType reactionType, Long userId) {
        this.reactionType = reactionType;
        this.userId = userId;
    }

    // Getters and Setters
    public ReactionType getReactionType() {
        return reactionType;
    }

    public void setReactionType(ReactionType reactionType) {
        this.reactionType = reactionType;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "CreateReactionDTO{" +
                "reactionType=" + reactionType +
                ", userId=" + userId +
                '}';
    }
}
