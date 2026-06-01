package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.ClaimJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.ClaimJpaRepository;
import com.insurance.app.domain.model.entity.Claim;
import com.insurance.app.domain.model.valueobject.ClaimStatus;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.repository.ClaimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ClaimPersistenceAdapter implements ClaimRepository {

    private final ClaimJpaRepository claimJpaRepository;

    @Override
    public Claim save(Claim claim) {
        ClaimJpaEntity jpaEntity = toJpaEntity(claim);
        ClaimJpaEntity savedJpaEntity = claimJpaRepository.save(jpaEntity);
        return toDomain(savedJpaEntity);
    }

    @Override
    public Optional<Claim> findById(Long id) {
        return claimJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Claim> findByClaimNumber(String claimNumber) {
        return claimJpaRepository.findByClaimNumber(claimNumber).map(this::toDomain);
    }

    @Override
    public List<Claim> findByClientId(String clientId) {
        return claimJpaRepository.findByClientId(clientId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Claim> findByPolicyId(Long policyId) {
        return claimJpaRepository.findByPolicyId(policyId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Claim> findByStatus(ClaimStatus status) {
        return claimJpaRepository.findByStatus(status).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private ClaimJpaEntity toJpaEntity(Claim claim) {
        if (claim == null) {
            return null;
        }
        String currency = null;
        if (claim.getClaimedAmount() != null) {
            currency = claim.getClaimedAmount().getCurrency();
        } else if (claim.getApprovedAmount() != null) {
            currency = claim.getApprovedAmount().getCurrency();
        }

        return ClaimJpaEntity.builder()
                .id(claim.getId())
                .claimNumber(claim.getClaimNumber())
                .policyId(claim.getPolicyId())
                .clientId(claim.getClientId())
                .claimedAmount(claim.getClaimedAmount() != null ? claim.getClaimedAmount().getAmount() : null)
                .approvedAmount(claim.getApprovedAmount() != null ? claim.getApprovedAmount().getAmount() : null)
                .currency(currency)
                .status(claim.getStatus())
                .submittedAt(claim.getSubmittedAt())
                .resolvedAt(claim.getResolvedAt())
                .description(claim.getDescription())
                .auditorId(claim.getAuditorId())
                .build();
    }

    private Claim toDomain(ClaimJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return Claim.builder()
                .id(jpaEntity.getId())
                .claimNumber(jpaEntity.getClaimNumber())
                .policyId(jpaEntity.getPolicyId())
                .clientId(jpaEntity.getClientId())
                .claimedAmount(jpaEntity.getClaimedAmount() != null ? Money.of(jpaEntity.getClaimedAmount(), jpaEntity.getCurrency()) : null)
                .approvedAmount(jpaEntity.getApprovedAmount() != null ? Money.of(jpaEntity.getApprovedAmount(), jpaEntity.getCurrency()) : null)
                .status(jpaEntity.getStatus())
                .submittedAt(jpaEntity.getSubmittedAt())
                .resolvedAt(jpaEntity.getResolvedAt())
                .description(jpaEntity.getDescription())
                .auditorId(jpaEntity.getAuditorId())
                .build();
    }
}
