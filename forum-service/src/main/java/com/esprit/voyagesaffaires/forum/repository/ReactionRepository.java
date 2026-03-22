package com.esprit.voyagesaffaires.forum.repository;

import com.esprit.voyagesaffaires.forum.enums.ReactionType;
import com.esprit.voyagesaffaires.forum.model.Reaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReactionRepository extends JpaRepository<Reaction, Long> {

    // Méthodes pour les réactions sur les posts
    Optional<Reaction> findByUserIdAndPostId(Long userId, Long postId);
    List<Reaction> findByPostId(Long postId);
    long countByPostIdAndReactionType(Long postId, ReactionType reactionType);

    // Méthodes pour les réactions sur les commentaires
    Optional<Reaction> findByUserIdAndCommentId(Long userId, Long commentId);
    List<Reaction> findByCommentId(Long commentId);
    long countByCommentIdAndReactionType(Long commentId, ReactionType reactionType);

    // Méthodes générales
    List<Reaction> findByUserId(Long userId);

    @Query("SELECT r FROM Reaction r WHERE r.post.id = :postId AND r.userId = :userId")
    Optional<Reaction> findByPostIdAndUserId(@Param("postId") Long postId, @Param("userId") Long userId);

    @Query("SELECT r FROM Reaction r WHERE r.commentId = :commentId AND r.userId = :userId")
    Optional<Reaction> findByCommentIdAndUserId(@Param("commentId") Long commentId, @Param("userId") Long userId);

    @Query("SELECT r FROM Reaction r WHERE r.post.id = :postId AND r.reactionType = :type")
    List<Reaction> findByPostIdAndType(@Param("postId") Long postId, @Param("type") ReactionType type);

    @Query("SELECT r FROM Reaction r WHERE r.commentId = :commentId AND r.reactionType = :type")
    List<Reaction> findByCommentIdAndType(@Param("commentId") Long commentId, @Param("type") ReactionType type);

    @Query("SELECT COUNT(r) FROM Reaction r WHERE r.post.id = :postId AND r.reactionType = :type")
    Long countByPostIdAndType(@Param("postId") Long postId, @Param("type") ReactionType type);

    @Query("SELECT COUNT(r) FROM Reaction r WHERE r.commentId = :commentId AND r.reactionType = :type")
    Long countByCommentIdAndType(@Param("commentId") Long commentId, @Param("type") ReactionType type);
}
