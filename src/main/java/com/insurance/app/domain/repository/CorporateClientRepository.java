package com.insurance.app.domain.repository;

import com.insurance.app.domain.model.entity.CorporateClient;

import java.util.Optional;

public interface CorporateClientRepository {
    CorporateClient save(CorporateClient client);
    Optional<CorporateClient> findById(Long id);
    Optional<CorporateClient> findByTaxId(String taxId);
    boolean existsByTaxId(String taxId);
}
