package com.example.springjpaalibek.controller;

import com.example.springjpaalibek.dto.UserDto;
import com.example.springjpaalibek.exception.NotFoundException;
import com.example.springjpaalibek.service.UserService;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerMockTest {

    @MockitoBean
    UserService userService;

    @Autowired
    MockMvc mockMvc;

    @Test
    @SneakyThrows
    void findById_shouldReturnUser_WhenCorrectIdGiven() {
        long userId = 1L;

        UserDto userDto = new UserDto();
        userDto.setId(userId);
        userDto.setName("Bob");
        userDto.setLogin("bobby123");
        userDto.setEmail("bobby123@mail.com");
        userDto.setCreatedAt(LocalDateTime.now());

        Mockito.when(userService.findById(userId))
                .thenReturn(userDto);

        mockMvc.perform(get("/users/" + userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(userId))
                .andExpect(jsonPath("$.name").value(userDto.getName()))
                .andExpect(jsonPath("$.login").value(userDto.getLogin()))
                .andExpect(jsonPath("$.email").value(userDto.getEmail()))
                .andExpect(jsonPath("$.createdAt").value(userDto.getCreatedAt().toString()));
    }

    @Test
    @SneakyThrows
    void findById_shouldReturnNotFound_WhenIncorrectIdGiven() {
        long userId = 99999;

        Mockito.when(userService.findById(userId))
                        .thenThrow(new NotFoundException("Пользователь с id=" + userId + " не найден"));

        mockMvc.perform(get("/users/" + userId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Пользователь с id=" + userId + " не найден"))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
