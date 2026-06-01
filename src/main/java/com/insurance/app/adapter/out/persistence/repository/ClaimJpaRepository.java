package com.insurance.app.adapter.out.persistence.repository;

import com.insurance.app.adapter.out.persistence.entity.ClaimJpaEntity;
import com.insurance.app.domain.model.valueobject.ClaimStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClaimJpaRepository extends JpaRepository<ClaimJpaEntity, Long> {
    Optional<ClaimJpaEntity> findByClaimNumber(String claimNumber);
    List<ClaimJpaEntity> findByClientId(String clientId);
    List<ClaimJpaEntity> findByPolicyId(Long policyId);
    List<ClaimJpaEntity> findByStatus(ClaimStatus status);
}
