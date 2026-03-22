package com.esprit.voyagesaffaires.forum.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateCommentDTO {
    
    @NotBlank(message = "Le contenu du commentaire est obligatoire")
    @Size(min = 1, max = 1000, message = "Le commentaire doit contenir entre 1 et 1000 caractères")
    private String content;
    
    @NotNull(message = "L'ID de l'auteur est obligatoire")
    private Long authorId;
    
    @NotBlank(message = "Le nom d'utilisateur de l'auteur est obligatoire")
    private String authorUsername;

    // Constructors
    public CreateCommentDTO() {}

    public CreateCommentDTO(String content, Long authorId, String authorUsername) {
        this.content = content;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
    }

    // Getters and Setters
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public String getAuthorUsername() {
        return authorUsername;
    }

    public void setAuthorUsername(String authorUsername) {
        this.authorUsername = authorUsername;
    }

    @Override
    public String toString() {
        return "CreateCommentDTO{" +
                "content='" + content + '\'' +
                ", authorId=" + authorId +
                ", authorUsername='" + authorUsername + '\'' +
                '}';
    }
}
