package com.example.springjpaalibek.repository;

import com.example.springjpaalibek.model.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("select u from User u left join fetch u.posts")
    List<User> findAllWithPosts(Pageable pageable);

    Optional<User> findByLogin(String login);

    // like
    Optional<User> findByName(String name);

    Optional<User> findByNameOrLogin(String name, String login);

    @Query("select u from User u where u.name = :str or u.login = :str")
    Optional<User> findByNameOrLogin(String str);

    Optional<User> findByNameIgnoreCase(String name);

    Optional<User> findByNameContains(String name);

    List<User> findByNameContainsIgnoreCase(String name, Pageable pageable);

    // findBy - select
    // deleteBy - delete

    // countBy - select count(*)
    long countById(long id);

    // existsBy - select count(*) > 0
    boolean existsById(long id);
}
