package com.insurance.app.domain.repository;

import com.insurance.app.domain.model.entity.Claim;
import com.insurance.app.domain.model.valueobject.ClaimStatus;

import java.util.List;
import java.util.Optional;

public interface ClaimRepository {
    Claim save(Claim claim);
    Optional<Claim> findById(Long id);
    Optional<Claim> findByClaimNumber(String claimNumber);
    List<Claim> findByClientId(String clientId);
    List<Claim> findByPolicyId(Long policyId);
    List<Claim> findByStatus(ClaimStatus status);
}
