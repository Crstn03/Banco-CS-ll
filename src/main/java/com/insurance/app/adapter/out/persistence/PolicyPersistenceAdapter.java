package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.PolicyJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.PolicyJpaRepository;
import com.insurance.app.domain.model.entity.Policy;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PolicyStatus;
import com.insurance.app.domain.repository.PolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class PolicyPersistenceAdapter implements PolicyRepository {

    private final PolicyJpaRepository policyJpaRepository;

    @Override
    public Policy save(Policy policy) {
        PolicyJpaEntity jpaEntity = toJpaEntity(policy);
        PolicyJpaEntity savedJpaEntity = policyJpaRepository.save(jpaEntity);
        return toDomain(savedJpaEntity);
    }

    @Override
    public Optional<Policy> findById(Long id) {
        return policyJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Policy> findByPolicyNumber(String policyNumber) {
        return policyJpaRepository.findByPolicyNumber(policyNumber).map(this::toDomain);
    }

    @Override
    public boolean existsByPolicyNumber(String policyNumber) {
        return policyJpaRepository.existsByPolicyNumber(policyNumber);
    }

    @Override
    public List<Policy> findByClientId(String clientId) {
        return policyJpaRepository.findByClientId(clientId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Policy> findByStatus(PolicyStatus status) {
        return policyJpaRepository.findByStatus(status).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private PolicyJpaEntity toJpaEntity(Policy policy) {
        if (policy == null) {
            return null;
        }
        String currency = null;
        if (policy.getPremium() != null) {
            currency = policy.getPremium().getCurrency();
        } else if (policy.getCoverageAmount() != null) {
            currency = policy.getCoverageAmount().getCurrency();
        }

        return PolicyJpaEntity.builder()
                .id(policy.getId())
                .policyNumber(policy.getPolicyNumber())
                .policyType(policy.getPolicyType())
                .clientId(policy.getClientId())
                .coverageAmount(policy.getCoverageAmount() != null ? policy.getCoverageAmount().getAmount() : null)
                .premiumAmount(policy.getPremium() != null ? policy.getPremium().getAmount() : null)
                .currency(currency)
                .status(policy.getStatus())
                .startDate(policy.getStartDate())
                .endDate(policy.getEndDate())
                .cancellationDate(policy.getCancellationDate())
                .build();
    }

    private Policy toDomain(PolicyJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return Policy.builder()
                .id(jpaEntity.getId())
                .policyNumber(jpaEntity.getPolicyNumber())
                .policyType(jpaEntity.getPolicyType())
                .clientId(jpaEntity.getClientId())
                .coverageAmount(jpaEntity.getCoverageAmount() != null ? Money.of(jpaEntity.getCoverageAmount(), jpaEntity.getCurrency()) : null)
                .premium(jpaEntity.getPremiumAmount() != null ? Money.of(jpaEntity.getPremiumAmount(), jpaEntity.getCurrency()) : null)
                .status(jpaEntity.getStatus())
                .startDate(jpaEntity.getStartDate())
                .endDate(jpaEntity.getEndDate())
                .cancellationDate(jpaEntity.getCancellationDate())
                .build();
    }
}
