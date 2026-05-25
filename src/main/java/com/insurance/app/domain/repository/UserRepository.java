package com.insurance.app.domain.repository;

import com.insurance.app.domain.model.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
    Optional<User> findByIdentificationNumber(String id);
    boolean existsByIdentificationNumber(String id);
    boolean existsByUsername(String username);
    List<User> findAll();
}
