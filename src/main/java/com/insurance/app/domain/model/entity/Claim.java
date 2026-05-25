package com.insurance.app.domain.model.entity;

import com.insurance.app.domain.exception.InvalidClaimStateTransitionException;
import com.insurance.app.domain.model.valueobject.ClaimStatus;
import com.insurance.app.domain.model.valueobject.Money;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Claim {
    private Long id;
    private String claimNumber;
    private Long policyId;
    private String clientId;
    private Money claimedAmount;
    private Money approvedAmount;
    private ClaimStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime resolvedAt;
    private String description;
    private Long auditorId;

    public void startReview() {
        if (this.status != ClaimStatus.SUBMITTED) {
            throw new InvalidClaimStateTransitionException("Claim can only transition to UNDER_REVIEW from SUBMITTED state");
        }
        this.status = ClaimStatus.UNDER_REVIEW;
    }

    public void approve(Long auditorId, Money approvedAmount) {
        if (this.status != ClaimStatus.UNDER_REVIEW) {
            throw new InvalidClaimStateTransitionException("Claim can only be approved from UNDER_REVIEW state");
        }
        this.status = ClaimStatus.APPROVED;
        this.auditorId = auditorId;
        this.approvedAmount = approvedAmount;
        this.resolvedAt = LocalDateTime.now();
    }

    public void reject(Long auditorId) {
        if (this.status != ClaimStatus.UNDER_REVIEW) {
            throw new InvalidClaimStateTransitionException("Claim can only be rejected from UNDER_REVIEW state");
        }
        this.status = ClaimStatus.REJECTED;
        this.auditorId = auditorId;
        this.resolvedAt = LocalDateTime.now();
    }

    public void markPaid() {
        if (this.status != ClaimStatus.APPROVED) {
            throw new InvalidClaimStateTransitionException("Claim can only be marked as PAID from APPROVED state");
        }
        this.status = ClaimStatus.PAID;
    }
}
