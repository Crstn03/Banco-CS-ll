package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.IndividualClientJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.IndividualClientJpaRepository;
import com.insurance.app.domain.model.entity.IndividualClient;
import com.insurance.app.domain.repository.IndividualClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class IndividualClientPersistenceAdapter implements IndividualClientRepository {

    private final IndividualClientJpaRepository individualClientJpaRepository;

    @Override
    public IndividualClient save(IndividualClient client) {
        IndividualClientJpaEntity jpaEntity = toJpaEntity(client);
        IndividualClientJpaEntity savedJpaEntity = individualClientJpaRepository.save(jpaEntity);
        return toDomain(savedJpaEntity);
    }

    @Override
    public Optional<IndividualClient> findById(Long id) {
        return individualClientJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<IndividualClient> findByIdentificationNumber(String id) {
        return individualClientJpaRepository.findByIdentificationNumber(id).map(this::toDomain);
    }

    @Override
    public boolean existsByIdentificationNumber(String id) {
        return individualClientJpaRepository.existsByIdentificationNumber(id);
    }

    private IndividualClientJpaEntity toJpaEntity(IndividualClient client) {
        if (client == null) {
            return null;
        }
        return IndividualClientJpaEntity.builder()
                .id(client.getId())
                .fullName(client.getFullName())
                .identificationNumber(client.getIdentificationNumber())
                .email(client.getEmail())
                .phone(client.getPhone())
                .birthDate(client.getBirthDate())
                .address(client.getAddress())
                .occupation(client.getOccupation())
                .build();
    }

    private IndividualClient toDomain(IndividualClientJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return IndividualClient.builder()
                .id(jpaEntity.getId())
                .fullName(jpaEntity.getFullName())
                .identificationNumber(jpaEntity.getIdentificationNumber())
                .email(jpaEntity.getEmail())
                .phone(jpaEntity.getPhone())
                .birthDate(jpaEntity.getBirthDate())
                .address(jpaEntity.getAddress())
                .occupation(jpaEntity.getOccupation())
                .build();
    }
}
