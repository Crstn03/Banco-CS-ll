package com.insurance.app.adapter.out.persistence.repository;

import com.insurance.app.adapter.out.persistence.entity.IndividualClientJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IndividualClientJpaRepository extends JpaRepository<IndividualClientJpaEntity, Long> {
    Optional<IndividualClientJpaEntity> findByIdentificationNumber(String identificationNumber);
    boolean existsByIdentificationNumber(String identificationNumber);
}
