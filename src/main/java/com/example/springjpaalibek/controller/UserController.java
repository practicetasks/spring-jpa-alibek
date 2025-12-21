package com.example.springjpaalibek.controller;

import com.example.springjpaalibek.dto.PostDto;
import com.example.springjpaalibek.dto.UserCreateDto;
import com.example.springjpaalibek.dto.UserDto;
import com.example.springjpaalibek.exception.NotFoundException;
import com.example.springjpaalibek.model.User;
import com.example.springjpaalibek.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    // GET /users/search?login=bob
    @GetMapping("/search")
    public List<User> findByName(@RequestParam String name, @RequestParam int page, @RequestParam int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findByNameContainsIgnoreCase(name, pageable);
    }

    @GetMapping
    public List<UserDto> findAll() {
        // join fetch/entity graph + pagination
        List<User> users = userRepository.findAll(PageRequest.of(0, 5)).getContent();
        List<UserDto> list = new ArrayList<>();
        for (User user : users) {
            UserDto userDto = new UserDto();
            userDto.setId(user.getId());
            userDto.setName(user.getName());
            userDto.setLogin(user.getLogin());
            userDto.setEmail(user.getEmail());
            userDto.setCreatedAt(user.getCreatedAt());
            userDto.setPosts(user.getPosts().stream().map(post -> {
                PostDto postDto = new PostDto();
                postDto.setId(post.getId());
                postDto.setDescription(post.getDescription());
                postDto.setCreatedAt(post.getCreatedAt());
                postDto.setAuthor(user.getLogin());
                return postDto;
            }).toList());
            list.add(userDto);
        }
        return list;
    }

    @GetMapping("/{id}")
    public UserDto findById(@PathVariable long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + id + " не найден"));

        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setLogin(user.getLogin());
        userDto.setEmail(user.getEmail());
        userDto.setCreatedAt(user.getCreatedAt());
        userDto.setPosts(user.getPosts().stream().map(post -> {
            PostDto postDto = new PostDto();
            postDto.setId(post.getId());
            postDto.setDescription(post.getDescription());
            postDto.setCreatedAt(post.getCreatedAt());
            postDto.setAuthor(user.getLogin());
            return postDto;
        }).toList());

        return userDto;
    }

    @PostMapping
    public User create(@RequestBody UserCreateDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setLogin(dto.getLogin());
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);
        return user;
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id) {
        userRepository.deleteById(id);
    }
}

// if (list.isEmpty) {
//      show("У вас пустой список")
// } else {
//      showItems();
// }