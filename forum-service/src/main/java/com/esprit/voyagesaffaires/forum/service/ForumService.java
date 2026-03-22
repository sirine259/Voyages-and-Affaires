package com.esprit.voyagesaffaires.forum.service;

import com.esprit.voyagesaffaires.forum.dto.*;
import com.esprit.voyagesaffaires.forum.model.Comment;
import com.esprit.voyagesaffaires.forum.model.Post;
import com.esprit.voyagesaffaires.forum.model.Reaction;
import com.esprit.voyagesaffaires.forum.repository.CommentRepository;
import com.esprit.voyagesaffaires.forum.repository.PostRepository;
import com.esprit.voyagesaffaires.forum.repository.ReactionRepository;
import com.esprit.voyagesaffaires.forum.enums.ReactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ForumService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final ReactionRepository reactionRepository;

    public ForumService(PostRepository postRepository, 
                       CommentRepository commentRepository, 
                       ReactionRepository reactionRepository) {
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
        this.reactionRepository = reactionRepository;
    }

    // ========== POSTS ==========

    public PostDTO createPost(CreatePostDTO createPostDTO) {
        Post post = new Post();
        post.setTitle(createPostDTO.getTitle());
        post.setContent(createPostDTO.getContent());
        post.setAuthorId(createPostDTO.getAuthorId());
        post.setAuthorUsername(createPostDTO.getAuthorUsername());
        post.setCategory(createPostDTO.getCategory());
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());
        post.setLikesCount(0);
        post.setDislikesCount(0);
        post.setViewsCount(0);
        post.setIsPinned(false);
        post.setIsLocked(false);

        Post savedPost = postRepository.save(post);
        return convertToPostDTO(savedPost);
    }

    public Page<PostDTO> getAllPosts(int page, int size, String sortBy, String sortDir, String search, String category) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
            Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        
        if (search != null && !search.trim().isEmpty()) {
            if (category != null && !category.trim().isEmpty()) {
                return postRepository.findByTitleContainingIgnoreCaseAndCategory(search, category, pageable)
                    .map(this::convertToPostDTO);
            } else {
                return postRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(search, search, pageable)
                    .map(this::convertToPostDTO);
            }
        } else if (category != null && !category.trim().isEmpty()) {
            return postRepository.findByCategory(category, pageable)
                .map(this::convertToPostDTO);
        } else {
            return postRepository.findAll(pageable).map(this::convertToPostDTO);
        }
    }

    public PostDTO getPostById(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        
        // Increment views count
        post.setViewsCount(post.getViewsCount() + 1);
        postRepository.save(post);
        
        return convertToPostDTO(post);
    }

    public PostDTO updatePost(Long id, UpdatePostDTO updatePostDTO) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        
        if (updatePostDTO.getTitle() != null) {
            post.setTitle(updatePostDTO.getTitle());
        }
        if (updatePostDTO.getContent() != null) {
            post.setContent(updatePostDTO.getContent());
        }
        if (updatePostDTO.getCategory() != null) {
            post.setCategory(updatePostDTO.getCategory());
        }
        post.setUpdatedAt(LocalDateTime.now());
        
        Post savedPost = postRepository.save(post);
        return convertToPostDTO(savedPost);
    }

    public void deletePost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new RuntimeException("Post not found with id: " + id);
        }
        postRepository.deleteById(id);
    }

    public List<PostDTO> getPopularPosts(int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by("likesCount").descending());
        return postRepository.findAll(pageable).getContent()
            .stream()
            .map(this::convertToPostDTO)
            .collect(Collectors.toList());
    }

    public List<PostDTO> getRecentPosts(int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by("createdAt").descending());
        return postRepository.findAll(pageable).getContent()
            .stream()
            .map(this::convertToPostDTO)
            .collect(Collectors.toList());
    }

    public Page<PostDTO> getPostsByUser(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return postRepository.findByAuthorId(userId, pageable)
            .map(this::convertToPostDTO);
    }

    public PostDTO pinPost(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        post.setIsPinned(true);
        post.setUpdatedAt(LocalDateTime.now());
        Post savedPost = postRepository.save(post);
        return convertToPostDTO(savedPost);
    }

    public PostDTO unpinPost(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        post.setIsPinned(false);
        post.setUpdatedAt(LocalDateTime.now());
        Post savedPost = postRepository.save(post);
        return convertToPostDTO(savedPost);
    }

    public PostDTO lockPost(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        post.setIsLocked(true);
        post.setUpdatedAt(LocalDateTime.now());
        Post savedPost = postRepository.save(post);
        return convertToPostDTO(savedPost);
    }

    public PostDTO unlockPost(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        post.setIsLocked(false);
        post.setUpdatedAt(LocalDateTime.now());
        Post savedPost = postRepository.save(post);
        return convertToPostDTO(savedPost);
    }

    // ========== COMMENTS ==========

    public CommentDTO addComment(Long postId, CreateCommentDTO createCommentDTO) {
        // Vérifier que le post existe
        if (!postRepository.existsById(postId)) {
            throw new RuntimeException("Post not found with id: " + postId);
        }
        
        Comment comment = new Comment();
        comment.setContent(createCommentDTO.getContent());
        comment.setAuthorId(createCommentDTO.getAuthorId());
        comment.setAuthorUsername(createCommentDTO.getAuthorUsername());
        comment.setPostId(postId);
        
        Comment savedComment = commentRepository.save(comment);
        return convertToCommentDTO(savedComment);
    }

    public Page<CommentDTO> getCommentsByPost(Long postId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").ascending());
        return commentRepository.findByPostId(postId, pageable)
            .map(this::convertToCommentDTO);
    }

    public CommentDTO updateComment(Long id, UpdateCommentDTO updateCommentDTO) {
        Comment comment = commentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Comment not found with id: " + id));
        
        comment.setContent(updateCommentDTO.getContent());
        
        Comment savedComment = commentRepository.save(comment);
        return convertToCommentDTO(savedComment);
    }

    public void deleteComment(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new RuntimeException("Comment not found with id: " + id);
        }
        commentRepository.deleteById(id);
    }

    // ========== REACTIONS ==========

    public ReactionDTO reactToPost(Long postId, CreateReactionDTO createReactionDTO) {
        // Vérifier que le post existe
        if (!postRepository.existsById(postId)) {
            throw new RuntimeException("Post not found with id: " + postId);
        }
        
        // Check if user already reacted
        reactionRepository.findByUserIdAndPostId(createReactionDTO.getUserId(), postId)
            .ifPresent(existingReaction -> {
                throw new RuntimeException("User already reacted to this post");
            });
        
        Reaction reaction = new Reaction();
        reaction.setReactionType(createReactionDTO.getReactionType());
        reaction.setUserId(createReactionDTO.getUserId());
        reaction.setPostId(postId);
        
        Reaction savedReaction = reactionRepository.save(reaction);
        
        // Update post reaction counts
        updatePostReactionCounts(postId);
        
        return convertToReactionDTO(savedReaction);
    }

    public ReactionDTO reactToComment(Long commentId, CreateReactionDTO createReactionDTO) {
        // Vérifier que le commentaire existe
        if (!commentRepository.existsById(commentId)) {
            throw new RuntimeException("Comment not found with id: " + commentId);
        }
        
        // Check if user already reacted
        reactionRepository.findByUserIdAndCommentId(createReactionDTO.getUserId(), commentId)
            .ifPresent(existingReaction -> {
                throw new RuntimeException("User already reacted to this comment");
            });
        
        Reaction reaction = new Reaction();
        reaction.setReactionType(createReactionDTO.getReactionType());
        reaction.setUserId(createReactionDTO.getUserId());
        reaction.setCommentId(commentId);
        
        Reaction savedReaction = reactionRepository.save(reaction);
        return convertToReactionDTO(savedReaction);
    }

    public void removeReactionFromPost(Long postId, Long userId) {
        reactionRepository.findByUserIdAndPostId(userId, postId)
            .ifPresent(reaction -> {
                reactionRepository.delete(reaction);
                updatePostReactionCounts(postId);
            });
    }

    public void removeReactionFromComment(Long commentId, Long userId) {
        reactionRepository.findByUserIdAndCommentId(userId, commentId)
            .ifPresent(reactionRepository::delete);
    }

    public List<ReactionDTO> getPostReactions(Long postId) {
        return reactionRepository.findByPostId(postId)
            .stream()
            .map(this::convertToReactionDTO)
            .collect(Collectors.toList());
    }

    public List<ReactionDTO> getCommentReactions(Long commentId) {
        return reactionRepository.findByCommentId(commentId)
            .stream()
            .map(this::convertToReactionDTO)
            .collect(Collectors.toList());
    }

    // ========== STATISTICS ==========

    public ForumStatisticsDTO getForumStatistics() {
        long totalPosts = postRepository.count();
        long totalComments = commentRepository.count();
        long totalReactions = reactionRepository.count();
        
        return new ForumStatisticsDTO(totalPosts, totalComments, totalReactions);
    }

    public PostStatisticsDTO getPostStatistics(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
        
        long commentsCount = commentRepository.countByPostId(id);
        long likesCount = reactionRepository.countByPostIdAndReactionType(id, ReactionType.LIKE);
        long dislikesCount = reactionRepository.countByPostIdAndReactionType(id, ReactionType.DISLIKE);
        
        return new PostStatisticsDTO(
            post.getViewsCount(),
            commentsCount,
            likesCount,
            dislikesCount
        );
    }

    // ========== SEARCH ==========

    public Page<PostDTO> searchPosts(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return postRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(query, query, pageable)
            .map(this::convertToPostDTO);
    }

    public List<String> getCategories() {
        return postRepository.findDistinctCategories();
    }

    // ========== HELPER METHODS ==========

    private void updatePostReactionCounts(Long postId) {
        long likesCount = reactionRepository.countByPostIdAndReactionType(postId, ReactionType.LIKE);
        long dislikesCount = reactionRepository.countByPostIdAndReactionType(postId, ReactionType.DISLIKE);
        
        Post post = postRepository.findById(postId).orElse(null);
        if (post != null) {
            post.setLikesCount((int) likesCount);
            post.setDislikesCount((int) dislikesCount);
            postRepository.save(post);
        }
    }

    private PostDTO convertToPostDTO(Post post) {
        PostDTO dto = new PostDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setAuthorId(post.getAuthorId());
        dto.setAuthorUsername(post.getAuthorUsername());
        dto.setLikesCount(post.getLikesCount());
        dto.setDislikesCount(post.getDislikesCount());
        dto.setViewsCount(post.getViewsCount());
        dto.setIsPinned(post.getIsPinned());
        dto.setIsLocked(post.getIsLocked());
        dto.setCategory(post.getCategory());
        dto.setCreatedAt(post.getCreatedAt());
        dto.setUpdatedAt(post.getUpdatedAt());
        return dto;
    }

    private CommentDTO convertToCommentDTO(Comment comment) {
        CommentDTO dto = new CommentDTO();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setAuthorId(comment.getAuthorId());
        dto.setAuthorUsername(comment.getAuthorUsername());
        dto.setPostId(comment.getPostId());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setUpdatedAt(comment.getUpdatedAt());
        return dto;
    }

    private ReactionDTO convertToReactionDTO(Reaction reaction) {
        ReactionDTO dto = new ReactionDTO();
        dto.setId(reaction.getId());
        dto.setReactionType(reaction.getReactionType());
        dto.setUserId(reaction.getUserId());
        dto.setPostId(reaction.getPostId());
        dto.setCommentId(reaction.getCommentId());
        dto.setCreatedAt(reaction.getCreatedAt());
        return dto;
    }
}
