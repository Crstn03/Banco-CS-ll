package com.insurance.app.adapter.out.persistence.repository;

import com.insurance.app.adapter.out.persistence.entity.PolicyJpaEntity;
import com.insurance.app.domain.model.valueobject.PolicyStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PolicyJpaRepository extends JpaRepository<PolicyJpaEntity, Long> {
    Optional<PolicyJpaEntity> findByPolicyNumber(String policyNumber);
    boolean existsByPolicyNumber(String policyNumber);
    List<PolicyJpaEntity> findByClientId(String clientId);
    List<PolicyJpaEntity> findByStatus(PolicyStatus status);
}
