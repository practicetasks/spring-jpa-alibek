package com.example.springjpaalibek.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String login;
    private String email;
    private LocalDateTime createdAt;
    private List<PostDto> posts;
}
