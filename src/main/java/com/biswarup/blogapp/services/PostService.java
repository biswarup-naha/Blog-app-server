package com.biswarup.blogapp.services;

import com.biswarup.blogapp.model.Post;
import com.biswarup.blogapp.model.User;
import com.biswarup.blogapp.repository.PostRepository;
import com.biswarup.blogapp.repository.UserRepository;
import com.biswarup.blogapp.utils.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository repo;
    private final UserRepository userRepo;

    public PostService(PostRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo=userRepo;
    }

    public List<Post> getAllPosts() {
        return repo.findAll();
    }

    public Post getPostById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Post getPostByUserId(Long id) {
        return (Post) repo.findByAuthorId(id);
    }

    public Post createPost(Long authorId, Post post){
        User author = userRepo.findById(authorId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        post.setAuthor(author);
        return repo.save(post);
    }

    public Post updatePost(Long id, Post post){
        return repo.save(post);
    }

    public void deletePost(Long id) {
        Post post=repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        post.setDeleted(true);
        repo.save(post);
    }

    public void deletePost(Long id, Boolean hardDelete) {
        repo.deleteById(id);
    }
}
