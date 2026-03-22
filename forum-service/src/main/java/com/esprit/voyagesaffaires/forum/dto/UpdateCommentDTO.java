package com.esprit.voyagesaffaires.forum.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UpdateCommentDTO {
    
    @NotBlank(message = "Le contenu du commentaire est obligatoire")
    @Size(min = 1, max = 1000, message = "Le commentaire doit contenir entre 1 et 1000 caractères")
    private String content;

    // Constructors
    public UpdateCommentDTO() {}

    public UpdateCommentDTO(String content) {
        this.content = content;
    }

    // Getters and Setters
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "UpdateCommentDTO{" +
                "content='" + content + '\'' +
                '}';
    }
}
