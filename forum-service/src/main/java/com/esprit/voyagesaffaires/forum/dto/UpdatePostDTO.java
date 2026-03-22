package com.esprit.voyagesaffaires.forum.dto;

import jakarta.validation.constraints.Size;

public class UpdatePostDTO {
    
    @Size(min = 3, max = 200, message = "Le titre doit contenir entre 3 et 200 caractères")
    private String title;
    
    @Size(min = 10, max = 5000, message = "Le contenu doit contenir entre 10 et 5000 caractères")
    private String content;
    
    @Size(max = 50, message = "La catégorie ne peut pas dépasser 50 caractères")
    private String category;

    // Constructors
    public UpdatePostDTO() {}

    public UpdatePostDTO(String title, String content, String category) {
        this.title = title;
        this.content = content;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "UpdatePostDTO{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}
