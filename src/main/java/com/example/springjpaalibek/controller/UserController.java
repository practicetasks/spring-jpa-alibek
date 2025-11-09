package com.example.springjpaalibek.controller;

import com.example.springjpaalibek.dto.UserCreateDto;
import com.example.springjpaalibek.exception.NotFoundException;
import com.example.springjpaalibek.model.User;
import com.example.springjpaalibek.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    // GET /users/search?login=bob
    @GetMapping("/search")
    public List<User> findByName(@RequestParam String name) {
        return userRepository.findByNameContainsIgnoreCase(name);
    }

    @GetMapping
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User findById(@PathVariable long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + id + " не найден"));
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