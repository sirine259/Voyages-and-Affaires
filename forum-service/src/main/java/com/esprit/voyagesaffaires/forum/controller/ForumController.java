package com.esprit.voyagesaffaires.forum.controller;

import com.esprit.voyagesaffaires.forum.dto.*;
import com.esprit.voyagesaffaires.forum.service.ForumService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/forum")
@Tag(name = "Forum", description = "API de gestion du forum")
@CrossOrigin(origins = "*")
public class ForumController {

    @Autowired
    private ForumService forumService;

    // ========== POSTS ==========

    @PostMapping("/posts")
    @Operation(summary = "Créer un nouveau post")
    public ResponseEntity<PostDTO> createPost(@Valid @RequestBody CreatePostDTO createPostDTO) {
        PostDTO post = forumService.createPost(createPostDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @GetMapping("/posts")
    @Operation(summary = "Obtenir tous les posts avec pagination")
    public ResponseEntity<Page<PostDTO>> getAllPosts(
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Sort by") @RequestParam(defaultValue = "createdAt") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "desc") String sortDir,
            @Parameter(description = "Search query") @RequestParam(required = false) String search,
            @Parameter(description = "Category filter") @RequestParam(required = false) String category) {
        Page<PostDTO> posts = forumService.getAllPosts(page, size, sortBy, sortDir, search, category);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/posts/{id}")
    @Operation(summary = "Obtenir un post par ID")
    public ResponseEntity<PostDTO> getPostById(@PathVariable Long id) {
        PostDTO post = forumService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    @PutMapping("/posts/{id}")
    @Operation(summary = "Mettre à jour un post")
    public ResponseEntity<PostDTO> updatePost(@PathVariable Long id, @Valid @RequestBody UpdatePostDTO updatePostDTO) {
        PostDTO post = forumService.updatePost(id, updatePostDTO);
        return ResponseEntity.ok(post);
    }

    @DeleteMapping("/posts/{id}")
    @Operation(summary = "Supprimer un post")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        forumService.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/posts/popular")
    @Operation(summary = "Obtenir les posts populaires")
    public ResponseEntity<List<PostDTO>> getPopularPosts(
            @Parameter(description = "Number of posts") @RequestParam(defaultValue = "10") int limit) {
        List<PostDTO> posts = forumService.getPopularPosts(limit);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/posts/recent")
    @Operation(summary = "Obtenir les posts récents")
    public ResponseEntity<List<PostDTO>> getRecentPosts(
            @Parameter(description = "Number of posts") @RequestParam(defaultValue = "10") int limit) {
        List<PostDTO> posts = forumService.getRecentPosts(limit);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/posts/user/{userId}")
    @Operation(summary = "Obtenir les posts d'un utilisateur")
    public ResponseEntity<Page<PostDTO>> getPostsByUser(
            @PathVariable Long userId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        Page<PostDTO> posts = forumService.getPostsByUser(userId, page, size);
        return ResponseEntity.ok(posts);
    }

    @PostMapping("/posts/{id}/pin")
    @Operation(summary = "Épingler un post")
    public ResponseEntity<PostDTO> pinPost(@PathVariable Long id) {
        PostDTO post = forumService.pinPost(id);
        return ResponseEntity.ok(post);
    }

    @PostMapping("/posts/{id}/unpin")
    @Operation(summary = "Désépingler un post")
    public ResponseEntity<PostDTO> unpinPost(@PathVariable Long id) {
        PostDTO post = forumService.unpinPost(id);
        return ResponseEntity.ok(post);
    }

    @PostMapping("/posts/{id}/lock")
    @Operation(summary = "Verrouiller un post")
    public ResponseEntity<PostDTO> lockPost(@PathVariable Long id) {
        PostDTO post = forumService.lockPost(id);
        return ResponseEntity.ok(post);
    }

    @PostMapping("/posts/{id}/unlock")
    @Operation(summary = "Déverrouiller un post")
    public ResponseEntity<PostDTO> unlockPost(@PathVariable Long id) {
        PostDTO post = forumService.unlockPost(id);
        return ResponseEntity.ok(post);
    }

    // ========== COMMENTS ==========

    @PostMapping("/posts/{postId}/comments")
    @Operation(summary = "Ajouter un commentaire à un post")
    public ResponseEntity<CommentDTO> addComment(
            @PathVariable Long postId,
            @Valid @RequestBody CreateCommentDTO createCommentDTO) {
        CommentDTO comment = forumService.addComment(postId, createCommentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(comment);
    }

    @GetMapping("/posts/{postId}/comments")
    @Operation(summary = "Obtenir les commentaires d'un post")
    public ResponseEntity<Page<CommentDTO>> getCommentsByPost(
            @PathVariable Long postId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        Page<CommentDTO> comments = forumService.getCommentsByPost(postId, page, size);
        return ResponseEntity.ok(comments);
    }

    @PutMapping("/comments/{id}")
    @Operation(summary = "Mettre à jour un commentaire")
    public ResponseEntity<CommentDTO> updateComment(@PathVariable Long id, @Valid @RequestBody UpdateCommentDTO updateCommentDTO) {
        CommentDTO comment = forumService.updateComment(id, updateCommentDTO);
        return ResponseEntity.ok(comment);
    }

    @DeleteMapping("/comments/{id}")
    @Operation(summary = "Supprimer un commentaire")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        forumService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

    // ========== REACTIONS ==========

    @PostMapping("/posts/{postId}/react")
    @Operation(summary = "Réagir à un post (like/dislike)")
    public ResponseEntity<ReactionDTO> reactToPost(
            @PathVariable Long postId,
            @Valid @RequestBody CreateReactionDTO createReactionDTO) {
        ReactionDTO reaction = forumService.reactToPost(postId, createReactionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(reaction);
    }

    @PostMapping("/comments/{commentId}/react")
    @Operation(summary = "Réagir à un commentaire (like/dislike)")
    public ResponseEntity<ReactionDTO> reactToComment(
            @PathVariable Long commentId,
            @Valid @RequestBody CreateReactionDTO createReactionDTO) {
        ReactionDTO reaction = forumService.reactToComment(commentId, createReactionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(reaction);
    }

    @DeleteMapping("/posts/{postId}/react/{userId}")
    @Operation(summary = "Supprimer la réaction d'un utilisateur sur un post")
    public ResponseEntity<Void> removeReactionFromPost(@PathVariable Long postId, @PathVariable Long userId) {
        forumService.removeReactionFromPost(postId, userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/comments/{commentId}/react/{userId}")
    @Operation(summary = "Supprimer la réaction d'un utilisateur sur un commentaire")
    public ResponseEntity<Void> removeReactionFromComment(@PathVariable Long commentId, @PathVariable Long userId) {
        forumService.removeReactionFromComment(commentId, userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/posts/{postId}/reactions")
    @Operation(summary = "Obtenir les réactions d'un post")
    public ResponseEntity<List<ReactionDTO>> getPostReactions(@PathVariable Long postId) {
        List<ReactionDTO> reactions = forumService.getPostReactions(postId);
        return ResponseEntity.ok(reactions);
    }

    @GetMapping("/comments/{commentId}/reactions")
    @Operation(summary = "Obtenir les réactions d'un commentaire")
    public ResponseEntity<List<ReactionDTO>> getCommentReactions(@PathVariable Long commentId) {
        List<ReactionDTO> reactions = forumService.getCommentReactions(commentId);
        return ResponseEntity.ok(reactions);
    }

    // ========== STATISTICS ==========

    @GetMapping("/statistics")
    @Operation(summary = "Obtenir les statistiques du forum")
    public ResponseEntity<ForumStatisticsDTO> getForumStatistics() {
        ForumStatisticsDTO statistics = forumService.getForumStatistics();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/posts/{id}/statistics")
    @Operation(summary = "Obtenir les statistiques d'un post")
    public ResponseEntity<PostStatisticsDTO> getPostStatistics(@PathVariable Long id) {
        PostStatisticsDTO statistics = forumService.getPostStatistics(id);
        return ResponseEntity.ok(statistics);
    }

    // ========== SEARCH ==========

    @GetMapping("/search")
    @Operation(summary = "Rechercher dans le forum")
    public ResponseEntity<Page<PostDTO>> searchPosts(
            @Parameter(description = "Search query") @RequestParam String query,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        Page<PostDTO> posts = forumService.searchPosts(query, page, size);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/categories")
    @Operation(summary = "Obtenir toutes les catégories")
    public ResponseEntity<List<String>> getCategories() {
        List<String> categories = forumService.getCategories();
        return ResponseEntity.ok(categories);
    }
}
