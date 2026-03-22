package com.esprit.voyagesaffaires.forum.dto;

public class ForumStatisticsDTO {
    private long totalPosts;
    private long totalComments;
    private long totalReactions;

    // Constructors
    public ForumStatisticsDTO() {}

    public ForumStatisticsDTO(long totalPosts, long totalComments, long totalReactions) {
        this.totalPosts = totalPosts;
        this.totalComments = totalComments;
        this.totalReactions = totalReactions;
    }

    // Getters and Setters
    public long getTotalPosts() {
        return totalPosts;
    }

    public void setTotalPosts(long totalPosts) {
        this.totalPosts = totalPosts;
    }

    public long getTotalComments() {
        return totalComments;
    }

    public void setTotalComments(long totalComments) {
        this.totalComments = totalComments;
    }

    public long getTotalReactions() {
        return totalReactions;
    }

    public void setTotalReactions(long totalReactions) {
        this.totalReactions = totalReactions;
    }

    @Override
    public String toString() {
        return "ForumStatisticsDTO{" +
                "totalPosts=" + totalPosts +
                ", totalComments=" + totalComments +
                ", totalReactions=" + totalReactions +
                '}';
    }
}
