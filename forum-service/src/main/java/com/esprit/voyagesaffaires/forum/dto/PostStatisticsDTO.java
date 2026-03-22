package com.esprit.voyagesaffaires.forum.dto;

public class PostStatisticsDTO {
    private long viewsCount;
    private long commentsCount;
    private long likesCount;
    private long dislikesCount;

    // Constructors
    public PostStatisticsDTO() {}

    public PostStatisticsDTO(long viewsCount, long commentsCount, long likesCount, long dislikesCount) {
        this.viewsCount = viewsCount;
        this.commentsCount = commentsCount;
        this.likesCount = likesCount;
        this.dislikesCount = dislikesCount;
    }

    // Getters and Setters
    public long getViewsCount() {
        return viewsCount;
    }

    public void setViewsCount(long viewsCount) {
        this.viewsCount = viewsCount;
    }

    public long getCommentsCount() {
        return commentsCount;
    }

    public void setCommentsCount(long commentsCount) {
        this.commentsCount = commentsCount;
    }

    public long getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(long likesCount) {
        this.likesCount = likesCount;
    }

    public long getDislikesCount() {
        return dislikesCount;
    }

    public void setDislikesCount(long dislikesCount) {
        this.dislikesCount = dislikesCount;
    }

    @Override
    public String toString() {
        return "PostStatisticsDTO{" +
                "viewsCount=" + viewsCount +
                ", commentsCount=" + commentsCount +
                ", likesCount=" + likesCount +
                ", dislikesCount=" + dislikesCount +
                '}';
    }
}
