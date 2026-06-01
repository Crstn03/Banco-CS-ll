package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.UserJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.UserJpaRepository;
import com.insurance.app.domain.model.entity.User;
import com.insurance.app.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UserPersistenceAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;

    @Override
    public User save(User user) {
        UserJpaEntity jpaEntity = toJpaEntity(user);
        UserJpaEntity savedJpaEntity = userJpaRepository.save(jpaEntity);
        return toDomain(savedJpaEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userJpaRepository.findByUsername(username).map(this::toDomain);
    }

    @Override
    public Optional<User> findByIdentificationNumber(String id) {
        return userJpaRepository.findByIdentificationNumber(id).map(this::toDomain);
    }

    @Override
    public boolean existsByIdentificationNumber(String id) {
        return userJpaRepository.existsByIdentificationNumber(id);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userJpaRepository.existsByUsername(username);
    }

    @Override
    public List<User> findAll() {
        return userJpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private UserJpaEntity toJpaEntity(User user) {
        if (user == null) {
            return null;
        }
        return UserJpaEntity.builder()
                .id(user.getId())
                .relatedEntityId(user.getRelatedEntityId())
                .fullName(user.getFullName())
                .identificationNumber(user.getIdentificationNumber())
                .email(user.getEmail())
                .phone(user.getPhone())
                .birthDate(user.getBirthDate())
                .address(user.getAddress())
                .role(user.getRole())
                .status(user.getStatus())
                .username(user.getUsername())
                .passwordHash(user.getPasswordHash())
                .build();
    }

    private User toDomain(UserJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return User.builder()
                .id(jpaEntity.getId())
                .relatedEntityId(jpaEntity.getRelatedEntityId())
                .fullName(jpaEntity.getFullName())
                .identificationNumber(jpaEntity.getIdentificationNumber())
                .email(jpaEntity.getEmail())
                .phone(jpaEntity.getPhone())
                .birthDate(jpaEntity.getBirthDate())
                .address(jpaEntity.getAddress())
                .role(jpaEntity.getRole())
                .status(jpaEntity.getStatus())
                .username(jpaEntity.getUsername())
                .passwordHash(jpaEntity.getPasswordHash())
                .build();
    }
}
