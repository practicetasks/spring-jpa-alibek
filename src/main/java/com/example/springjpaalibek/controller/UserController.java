package com.example.springjpaalibek.controller;

import com.example.springjpaalibek.dto.UserCreateDto;
import com.example.springjpaalibek.dto.UserDto;
import com.example.springjpaalibek.model.User;
import com.example.springjpaalibek.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @GetMapping("/search")
    public List<User> findByName(
            @RequestParam String name,
            @RequestParam int page,
            @RequestParam int size
    ) {
        return userService.findByName(name, page, size);
    }

    @GetMapping
    public List<UserDto> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public UserDto findById(@PathVariable long id) {
        return userService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDto create(@Valid @RequestBody UserCreateDto dto) {
        return userService.create(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id) {
        userService.deleteById(id);
    }
}

// if (list.isEmpty) {
//      show("У вас пустой список")
// } else {
//      showItems();
// }