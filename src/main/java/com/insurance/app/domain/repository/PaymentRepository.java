package com.insurance.app.domain.repository;

import com.insurance.app.domain.model.entity.Payment;
import com.insurance.app.domain.model.valueobject.PaymentStatus;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository {
    Payment save(Payment payment);
    Optional<Payment> findById(Long id);
    List<Payment> findByStatus(PaymentStatus status);
    List<Payment> findByCreatorUserId(Long userId);
    List<Payment> findByPolicyNumber(String policyNumber);
    List<Payment> findPendingExpired(int expirationMinutes);
}
