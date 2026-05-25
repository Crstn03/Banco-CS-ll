package com.insurance.app.domain.repository;

import com.insurance.app.domain.model.entity.Policy;
import com.insurance.app.domain.model.valueobject.PolicyStatus;

import java.util.List;
import java.util.Optional;

public interface PolicyRepository {
    Policy save(Policy policy);
    Optional<Policy> findById(Long id);
    Optional<Policy> findByPolicyNumber(String policyNumber);
    boolean existsByPolicyNumber(String policyNumber);
    List<Policy> findByClientId(String clientId);
    List<Policy> findByStatus(PolicyStatus status);
}
