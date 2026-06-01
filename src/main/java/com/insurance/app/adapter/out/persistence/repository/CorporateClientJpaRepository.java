package com.insurance.app.adapter.out.persistence.repository;

import com.insurance.app.adapter.out.persistence.entity.CorporateClientJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CorporateClientJpaRepository extends JpaRepository<CorporateClientJpaEntity, Long> {
    Optional<CorporateClientJpaEntity> findByTaxId(String taxId);
    boolean existsByTaxId(String taxId);
}
