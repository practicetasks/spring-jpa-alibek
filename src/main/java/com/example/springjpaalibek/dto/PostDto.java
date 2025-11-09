package com.example.springjpaalibek.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostDto {
    private Long id;
    private String description;
    private LocalDateTime createdAt;
    private String author;
    private Integer likes;
}
