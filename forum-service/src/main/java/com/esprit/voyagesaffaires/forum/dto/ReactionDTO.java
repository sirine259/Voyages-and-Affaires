package com.esprit.voyagesaffaires.forum.dto;

import com.esprit.voyagesaffaires.forum.enums.ReactionType;
import java.time.LocalDateTime;

public class ReactionDTO {
    private Long id;
    private ReactionType reactionType;
    private Long userId;
    private Long postId;
    private Long commentId;
    private LocalDateTime createdAt;

    // Constructors
    public ReactionDTO() {}

    public ReactionDTO(Long id, ReactionType reactionType, Long userId, Long postId, 
                      Long commentId, LocalDateTime createdAt) {
        this.id = id;
        this.reactionType = reactionType;
        this.userId = userId;
        this.postId = postId;
        this.commentId = commentId;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public Long getCommentId() {
        return commentId;
    }

    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "ReactionDTO{" +
                "id=" + id +
                ", reactionType=" + reactionType +
                ", userId=" + userId +
                ", postId=" + postId +
                ", commentId=" + commentId +
                ", createdAt=" + createdAt +
                '}';
    }
}
