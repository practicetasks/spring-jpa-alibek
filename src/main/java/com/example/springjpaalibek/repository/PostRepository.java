package com.example.springjpaalibek.repository;

import com.example.springjpaalibek.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
