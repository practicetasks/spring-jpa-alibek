package com.example.springjpaalibek.service;

import com.example.springjpaalibek.dto.UserCreateDto;
import com.example.springjpaalibek.dto.UserDto;
import com.example.springjpaalibek.exception.NotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureTestDatabase // h2
public class UserServiceTest {
    @Autowired
    UserService userService;

    // тест - где должен вернуть пользователя
    @Test
    void findById_shouldReturnUser() {
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setEmail("bobbbb@mail.ru");
        userCreateDto.setName("bob updated");
        userCreateDto.setLogin("bobbbb");

        long userId = userService.create(userCreateDto).getId();

        UserDto user = userService.findById(userId);

        Assertions.assertEquals(userId, user.getId());
        Assertions.assertEquals("bob updated", user.getName());
        Assertions.assertEquals("bobbbb", user.getLogin());
        Assertions.assertEquals("bobbbb@mail.ru", user.getEmail());
    }

    // тест - где не должен вернуть пользователя
    @Test
    void findById_shouldThrowException_whenIncorrectIdGiven() {
        long userId = 9999;

        NotFoundException ex = Assertions.assertThrows(
                NotFoundException.class,
                () -> userService.findById(userId)
        );
        Assertions.assertEquals("Пользователь с id=" + userId + " не найден", ex.getMessage());
    }

    @Test
    void deleteById_shouldDelete_WhenCorrectIdGiven() {
        UserCreateDto userCreateDto = UserCreateDto.builder()
                .login("bob")
                .name("bob")
                .email("bob@email.com")
                .build();

        UserDto userDto = userService.create(userCreateDto);

        userService.deleteById(userDto.getId());

        NotFoundException ex = Assertions.assertThrows(NotFoundException.class, () -> {
            userService.findById(userDto.getId());
        });
        Assertions.assertEquals("Пользователь с id=" + userDto.getId() + " не найден", ex.getMessage());
    }

    @Test
    void deleteById_shouldNotDelete_WhenIncorrectIdGiven() {
        UserCreateDto userCreateDto = UserCreateDto.builder()
                .login("bob")
                .name("bob")
                .email("bob@email.com")
                .build();

        UserDto userDto = userService.create(userCreateDto);
        long wrongId = userDto.getId() + 1;

        userService.deleteById(wrongId);

        Assertions.assertDoesNotThrow(() -> {
            userService.findById(userDto.getId());
        });
    }
}
