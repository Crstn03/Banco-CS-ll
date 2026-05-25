package com.insurance.app.domain.repository;

import com.insurance.app.domain.model.entity.IndividualClient;

import java.util.Optional;

public interface IndividualClientRepository {
    IndividualClient save(IndividualClient client);
    Optional<IndividualClient> findById(Long id);
    Optional<IndividualClient> findByIdentificationNumber(String id);
    boolean existsByIdentificationNumber(String id);
}
