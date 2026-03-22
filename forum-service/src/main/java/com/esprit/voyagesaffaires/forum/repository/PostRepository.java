package com.esprit.voyagesaffaires.forum.repository;

import com.esprit.voyagesaffaires.forum.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Recherche par titre contenant le mot-clé
    Page<Post> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    
    // Recherche par titre et catégorie
    Page<Post> findByTitleContainingIgnoreCaseAndCategory(String title, String category, Pageable pageable);
    
    // Recherche par catégorie
    Page<Post> findByCategory(String category, Pageable pageable);
    
    // Recherche par auteur
    Page<Post> findByAuthorId(Long authorId, Pageable pageable);
    
    // Recherche par titre ou contenu
    Page<Post> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content, Pageable pageable);
    
    // Obtenir les catégories distinctes
    @Query("SELECT DISTINCT p.category FROM Post p WHERE p.category IS NOT NULL")
    List<String> findDistinctCategories();

    @Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword% OR p.content LIKE %:keyword%")
    Page<Post> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT p FROM Post p ORDER BY p.createdAt DESC")
    Page<Post> findRecentPosts(Pageable pageable);

    @Query("SELECT p FROM Post p ORDER BY (p.likesCount - p.dislikesCount) DESC")
    Page<Post> findMostLikedPosts(Pageable pageable);

    @Query("SELECT p FROM Post p WHERE p.isPinned = true ORDER BY p.createdAt DESC")
    List<Post> findPinnedPosts();

    @Query("SELECT p FROM Post p WHERE p.isLocked = false ORDER BY p.createdAt DESC")
    Page<Post> findActivePosts(Pageable pageable);

    @Query("SELECT COUNT(p) FROM Post p WHERE p.authorId = :authorId")
    Long countByAuthor(@Param("authorId") Long authorId);
}
