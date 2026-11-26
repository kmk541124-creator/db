package me.kimmukwan.db.domain.user.repository;

import me.kimmukwan.db.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Long id(Long id);
}
