package com.insurance.app.domain.model.entity;

import com.insurance.app.domain.exception.InvalidPaymentStateException;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PaymentStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    private Long id;
    private String policyNumber;
    private Money amount;
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;
    private PaymentStatus status;
    private Long creatorUserId;
    private Long approverUserId;

    public void process(Long approverId) {
        if (this.status != PaymentStatus.PENDING_APPROVAL) {
            throw new InvalidPaymentStateException("Payment can only be processed from PENDING_APPROVAL state");
        }
        this.status = PaymentStatus.PROCESSED;
        this.approverUserId = approverId;
        this.processedAt = LocalDateTime.now();
    }

    public void reject(Long approverId) {
        if (this.status != PaymentStatus.PENDING_APPROVAL) {
            throw new InvalidPaymentStateException("Payment can only be rejected from PENDING_APPROVAL state");
        }
        this.status = PaymentStatus.REJECTED;
        this.approverUserId = approverId;
        this.processedAt = LocalDateTime.now();
    }

    public void expire() {
        if (this.status != PaymentStatus.PENDING_APPROVAL) {
            throw new InvalidPaymentStateException("Payment can only be expired from PENDING_APPROVAL state");
        }
        this.status = PaymentStatus.EXPIRED;
        this.processedAt = LocalDateTime.now();
    }

    public boolean isExpired(int expirationMinutes) {
        return this.status == PaymentStatus.PENDING_APPROVAL 
                && LocalDateTime.now().isAfter(this.createdAt.plusMinutes(expirationMinutes));
    }
}
