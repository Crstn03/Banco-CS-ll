package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.CorporateClientJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.CorporateClientJpaRepository;
import com.insurance.app.domain.model.entity.CorporateClient;
import com.insurance.app.domain.repository.CorporateClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CorporateClientPersistenceAdapter implements CorporateClientRepository {

    private final CorporateClientJpaRepository corporateClientJpaRepository;

    @Override
    public CorporateClient save(CorporateClient client) {
        CorporateClientJpaEntity jpaEntity = toJpaEntity(client);
        CorporateClientJpaEntity savedJpaEntity = corporateClientJpaRepository.save(jpaEntity);
        return toDomain(savedJpaEntity);
    }

    @Override
    public Optional<CorporateClient> findById(Long id) {
        return corporateClientJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<CorporateClient> findByTaxId(String taxId) {
        return corporateClientJpaRepository.findByTaxId(taxId).map(this::toDomain);
    }

    @Override
    public boolean existsByTaxId(String taxId) {
        return corporateClientJpaRepository.existsByTaxId(taxId);
    }

    private CorporateClientJpaEntity toJpaEntity(CorporateClient client) {
        if (client == null) {
            return null;
        }
        return CorporateClientJpaEntity.builder()
                .id(client.getId())
                .companyName(client.getCompanyName())
                .taxId(client.getTaxId())
                .email(client.getEmail())
                .phone(client.getPhone())
                .address(client.getAddress())
                .legalRepresentativeId(client.getLegalRepresentativeId())
                .industry(client.getIndustry())
                .build();
    }

    private CorporateClient toDomain(CorporateClientJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return CorporateClient.builder()
                .id(jpaEntity.getId())
                .companyName(jpaEntity.getCompanyName())
                .taxId(jpaEntity.getTaxId())
                .email(jpaEntity.getEmail())
                .phone(jpaEntity.getPhone())
                .address(jpaEntity.getAddress())
                .legalRepresentativeId(jpaEntity.getLegalRepresentativeId())
                .industry(jpaEntity.getIndustry())
                .build();
    }
}
