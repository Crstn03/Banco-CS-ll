package com.insurance.app.adapter.out.persistence.repository;

import com.insurance.app.adapter.out.persistence.entity.PaymentJpaEntity;
import com.insurance.app.domain.model.valueobject.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentJpaRepository extends JpaRepository<PaymentJpaEntity, Long> {
    List<PaymentJpaEntity> findByStatus(PaymentStatus status);
    List<PaymentJpaEntity> findByCreatorUserId(Long creatorUserId);
    List<PaymentJpaEntity> findByPolicyNumber(String policyNumber);
    List<PaymentJpaEntity> findByStatusAndCreatedAtBefore(PaymentStatus status, LocalDateTime threshold);
}
