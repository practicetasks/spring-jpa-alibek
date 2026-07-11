package com.example.springjpaalibek.service;

import com.example.springjpaalibek.dto.PostDto;
import com.example.springjpaalibek.dto.UserCreateDto;
import com.example.springjpaalibek.dto.UserDto;
import com.example.springjpaalibek.exception.NotFoundException;
import com.example.springjpaalibek.model.User;
import com.example.springjpaalibek.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> findByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.findByNameContainsIgnoreCase(name, pageable);
    }

    public List<UserDto> findAll() {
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

    @Transactional(readOnly = true)
    // add connect
    public UserDto findById(long id) {
        User user = userRepository.findById(id) // select * from users where id = 1
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + id + " не найден"));


        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setLogin(user.getLogin());
        userDto.setEmail(user.getEmail());
        userDto.setCreatedAt(user.getCreatedAt());
        userDto.setPosts(user.getPosts().stream().map(post -> { // select * from posts where author_id = ?
            PostDto postDto = new PostDto();
            postDto.setId(post.getId());
            postDto.setDescription(post.getDescription());
            postDto.setCreatedAt(post.getCreatedAt());
            postDto.setAuthor(user.getLogin());
            return postDto;
        }).toList());

        return userDto;
    }
    // close connect

    public UserDto create(UserCreateDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setLogin(dto.getLogin());
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setLogin(user.getLogin());
        userDto.setEmail(user.getEmail());
        userDto.setCreatedAt(user.getCreatedAt());

        return userDto;
    }

    public void deleteById(long id) {
        userRepository.deleteById(id);
    }
}
