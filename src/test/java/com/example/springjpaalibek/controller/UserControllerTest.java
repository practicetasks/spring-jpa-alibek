package com.example.springjpaalibek.controller;

import com.example.springjpaalibek.dto.UserCreateDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
public class UserControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    // POST /users
    @Test
    @SneakyThrows
    void create_shouldReturnCreatedUser_WhenCorrectDataGiven() {
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setName("Bob");
        userCreateDto.setLogin("bob123");
        userCreateDto.setEmail("bob123@mail.com");

        String json = objectMapper.writeValueAsString(userCreateDto);

        RequestBuilder request = post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json);

        mockMvc.perform(request)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value(userCreateDto.getName()))
                .andExpect(jsonPath("$.login").value(userCreateDto.getLogin()))
                .andExpect(jsonPath("$.email").value(userCreateDto.getEmail()))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    @SneakyThrows
    void create_shouldReturnBadRequest_WhenLoginHasSpace() {
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setName("Bob");
        userCreateDto.setLogin("bob 123");
        userCreateDto.setEmail("bob123@mail.com");

        String json = objectMapper.writeValueAsString(userCreateDto);

        RequestBuilder request = post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json);

        mockMvc.perform(request)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("Логин не может содержать пробела")));
    }

    @Test
    @SneakyThrows
    void create_shouldReturnBadRequest_WhenLoginAndEmailHasntGiven() {
        UserCreateDto userCreateDto = new UserCreateDto();
        userCreateDto.setName("Bob");

        String json = objectMapper.writeValueAsString(userCreateDto);

        RequestBuilder request = post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json);

        mockMvc.perform(request)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("Почта не должна быть пустой")))
                .andExpect(jsonPath("$.message", containsString("Логин не должен быть пустым")));
    }


    // mockMvc.perform(RequestBuilder) - отправка запроса и получение результата
    // RequestBuilder - интерфейс описывающий запрос, где нужно указать путь, метод, тело, заголовки в тд
    // MockMvcRequestBuilders - утилитарный класс, для получения реализаций RequestBuilder используя такие методы как:
    //  - get(путь)
    //  - post(путь)
    //  - put(путь)
    //  - и тд

    // ResultActions - тип, описывающий http-ответ, предоставляет методы для проверки результата (статус, тело)
    //   andExpect(ResultMatcher) - проверка результата (статус, тело)
    // ResultMatcher - интерфейс, описывающий проверку ответа
    // MockMvcResultMatchers - утилитарный класс, для получения реализаций ResultMatcher, используя такие методы как:
    //  status().isOk() - проверка, на то что статус 200 OK
    //  status().isCreated() - проверка, на то что статус 201 CREATED
    //  status().isNotFound() - проверка, на то что статус 404 NOT FOUND

    //  jsonPath(выражение) - позволяет проверять тело
    //  $ - результат (который может быть в виде объекта или массива)
    //  $.id - обращение к полю id
    //  $.createdAt - обращение к полю createdAt
    //  $.author.id - обращение к полю id вложенного объекта author

    //  $[0] - обращение к первому элементу массива
    //  $[0].id - обращение к id первому элементу массива

    // GET /users/{id} - тест, где получаем юзера по id


//    @Test
//    @SneakyThrows
//    void findById_shouldReturnUser_WhenCorrectIdGiven() {
//        long userId = 1;
//
//        ResultActions resultActions = mockMvc.perform(MockMvcRequestBuilders.get("/users/" + userId));
//        resultActions.andExpect(MockMvcResultMatchers.status().isOk());
//        resultActions.andExpect(MockMvcResultMatchers.jsonPath("$.id").value(userId));
//        resultActions.andExpect(MockMvcResultMatchers.jsonPath("$.name").value("bob updated"));
//        resultActions.andExpect(MockMvcResultMatchers.jsonPath("$.login").value("bobbbb"));
//        resultActions.andExpect(MockMvcResultMatchers.jsonPath("$.email").value("bobbbb@mail.ru"));
//        resultActions.andExpect(MockMvcResultMatchers.jsonPath("$.createdAt").value("2025-10-04T19:58:44.2543"));
//    }
//
//    // GET /users/{id} - тест, где не получаем юзера по id, 404
//    @Test
//    @SneakyThrows
//    void findById_shouldReturnNotFound_WhenIncorrectIdGiven() {
//        long userId = 99999;
//
//        mockMvc.perform(get("/users/" + userId))
//                .andExpect(status().isNotFound())
//                .andExpect(jsonPath("$.message").value("Пользователь с id=" + userId + " не найден"))
//                .andExpect(jsonPath("$.timestamp").exists());
//    }

}
