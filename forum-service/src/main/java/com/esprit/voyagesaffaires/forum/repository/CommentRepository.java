package com.esprit.voyagesaffaires.forum.repository;

import com.esprit.voyagesaffaires.forum.model.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Recherche par postId (utilise le champ postId directement)
    Page<Comment> findByPostId(Long postId, Pageable pageable);
    
    // Compter les commentaires par postId
    long countByPostId(Long postId);

    @Query("SELECT c FROM Comment c WHERE c.post.id = :postId ORDER BY c.createdAt ASC")
    Page<Comment> findByPostIdWithJoin(@Param("postId") Long postId, Pageable pageable);

    @Query("SELECT c FROM Comment c WHERE c.post.id = :postId AND c.parentCommentId IS NULL ORDER BY c.createdAt ASC")
    List<Comment> findTopLevelCommentsByPostId(@Param("postId") Long postId);

    @Query("SELECT c FROM Comment c WHERE c.parentCommentId = :parentCommentId ORDER BY c.createdAt ASC")
    List<Comment> findRepliesByParentCommentId(@Param("parentCommentId") Long parentCommentId);

    @Query("SELECT c FROM Comment c WHERE c.authorId = :authorId")
    Page<Comment> findByAuthor(@Param("authorId") Long authorId, Pageable pageable);

    @Query("SELECT COUNT(c) FROM Comment c WHERE c.authorId = :authorId")
    Long countByAuthor(@Param("authorId") Long authorId);
}
