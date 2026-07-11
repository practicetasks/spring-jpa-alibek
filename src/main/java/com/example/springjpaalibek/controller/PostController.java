package com.example.springjpaalibek.controller;

import com.example.springjpaalibek.dto.PostDto;
import com.example.springjpaalibek.exception.NotFoundException;
import com.example.springjpaalibek.model.Post;
import com.example.springjpaalibek.model.User;
import com.example.springjpaalibek.repository.PostRepository;
import com.example.springjpaalibek.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostController {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @PostMapping
    public Post create(@RequestBody Post post, @RequestParam long authorId) {
        User user = userRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + authorId + " не найден"));

        post.setCreatedAt(LocalDateTime.now());
        post.setAuthor(user);

        postRepository.save(post);
        return post;
    }

    @GetMapping
    public List<PostDto> findAll() {
        List<Post> posts = postRepository.findAllWithAuthor();
        List<PostDto> list = new ArrayList<>();
        for (Post post : posts) {
            PostDto postDto = new PostDto();
            postDto.setId(post.getId());
            postDto.setDescription(post.getDescription());
            postDto.setCreatedAt(post.getCreatedAt());
            postDto.setAuthor(post.getAuthor().getLogin());
            list.add(postDto);
        }
        // n + 1
        return list;
    }

    @GetMapping("/{id}")
    public PostDto findById(@PathVariable long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Пост с id=" + id + " не найден"));

        PostDto postDto = new PostDto();
        postDto.setId(post.getId());
        postDto.setDescription(post.getDescription());
        postDto.setCreatedAt(post.getCreatedAt());
        postDto.setAuthor(post.getAuthor().getLogin());

        return postDto;
    }

    @PutMapping("/{postId}/likes/{userId}")
    public void addLike(@PathVariable Long postId, @PathVariable Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост с id=" + postId + " не найден"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + userId + " не найден"));

        post.getLikes().add(user);
        postRepository.save(post);
    }

    @DeleteMapping("/{postId}/likes/{userId}")
    public void removeLike(@PathVariable Long postId, @PathVariable Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Пост с id=" + postId + " не найден"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + userId + " не найден"));

        post.getLikes().remove(user);
        postRepository.save(post);
    }
}

// spring data jpa
// dto
// pagination
// join fetch, n + 1, entityGraph
// transactional

