package com.example.springjpaalibek.service;

import com.example.springjpaalibek.dto.UserDto;
import com.example.springjpaalibek.exception.NotFoundException;
import com.example.springjpaalibek.model.User;
import com.example.springjpaalibek.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class UserServiceMockTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    void findById_shouldReturnUser() {
        long userId = 1;

        User existingUser = new User();
        existingUser.setId(userId);
        existingUser.setName("bob updated");
        existingUser.setLogin("bobbbb");
        existingUser.setEmail("bobbbb@mail.ru");

        Mockito.when(userRepository.findById(userId))
                .thenReturn(Optional.of(existingUser));

        UserDto user = userService.findById(userId);

        Assertions.assertEquals(userId, user.getId());
        Assertions.assertEquals("bob updated", user.getName());
        Assertions.assertEquals("bobbbb", user.getLogin());
        Assertions.assertEquals("bobbbb@mail.ru", user.getEmail());
    }

    @Test
    void findById_shouldThrowException_whenIncorrectIdGiven() {
        long userId = 9999;

        NotFoundException ex = Assertions.assertThrows(
                NotFoundException.class,
                () -> userService.findById(userId)
        );
        Assertions.assertEquals("Пользователь с id=" + userId + " не найден", ex.getMessage());
    }
}
