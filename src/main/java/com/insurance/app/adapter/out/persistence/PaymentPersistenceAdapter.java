package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.PaymentJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.PaymentJpaRepository;
import com.insurance.app.domain.model.entity.Payment;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PaymentStatus;
import com.insurance.app.domain.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class PaymentPersistenceAdapter implements PaymentRepository {

    private final PaymentJpaRepository paymentJpaRepository;

    @Override
    public Payment save(Payment payment) {
        PaymentJpaEntity jpaEntity = toJpaEntity(payment);
        PaymentJpaEntity savedJpaEntity = paymentJpaRepository.save(jpaEntity);
        return toDomain(savedJpaEntity);
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return paymentJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Payment> findByStatus(PaymentStatus status) {
        return paymentJpaRepository.findByStatus(status).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Payment> findByCreatorUserId(Long userId) {
        return paymentJpaRepository.findByCreatorUserId(userId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Payment> findByPolicyNumber(String policyNumber) {
        return paymentJpaRepository.findByPolicyNumber(policyNumber).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Payment> findPendingExpired(int expirationMinutes) {
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(expirationMinutes);
        return paymentJpaRepository.findByStatusAndCreatedAtBefore(PaymentStatus.PENDING_APPROVAL, threshold).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private PaymentJpaEntity toJpaEntity(Payment payment) {
        if (payment == null) {
            return null;
        }
        return PaymentJpaEntity.builder()
                .id(payment.getId())
                .policyNumber(payment.getPolicyNumber())
                .amount(payment.getAmount() != null ? payment.getAmount().getAmount() : null)
                .currency(payment.getAmount() != null ? payment.getAmount().getCurrency() : null)
                .createdAt(payment.getCreatedAt())
                .processedAt(payment.getProcessedAt())
                .status(payment.getStatus())
                .creatorUserId(payment.getCreatorUserId())
                .approverUserId(payment.getApproverUserId())
                .build();
    }

    private Payment toDomain(PaymentJpaEntity jpaEntity) {
        if (jpaEntity == null) {
            return null;
        }
        return Payment.builder()
                .id(jpaEntity.getId())
                .policyNumber(jpaEntity.getPolicyNumber())
                .amount(jpaEntity.getAmount() != null ? Money.of(jpaEntity.getAmount(), jpaEntity.getCurrency()) : null)
                .createdAt(jpaEntity.getCreatedAt())
                .processedAt(jpaEntity.getProcessedAt())
                .status(jpaEntity.getStatus())
                .creatorUserId(jpaEntity.getCreatorUserId())
                .approverUserId(jpaEntity.getApproverUserId())
                .build();
    }
}
