package com.esprit.voyagesaffaires.forum.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreatePostDTO {
    
    @NotBlank(message = "Le titre est obligatoire")
    @Size(min = 3, max = 200, message = "Le titre doit contenir entre 3 et 200 caractères")
    private String title;
    
    @NotBlank(message = "Le contenu est obligatoire")
    @Size(min = 10, max = 5000, message = "Le contenu doit contenir entre 10 et 5000 caractères")
    private String content;
    
    @NotNull(message = "L'ID de l'auteur est obligatoire")
    private Long authorId;
    
    @NotBlank(message = "Le nom d'utilisateur de l'auteur est obligatoire")
    private String authorUsername;
    
    @Size(max = 50, message = "La catégorie ne peut pas dépasser 50 caractères")
    private String category;

    // Constructors
    public CreatePostDTO() {}

    public CreatePostDTO(String title, String content, Long authorId, String authorUsername, String category) {
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.category = category;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "CreatePostDTO{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", authorId=" + authorId +
                ", authorUsername='" + authorUsername + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}
