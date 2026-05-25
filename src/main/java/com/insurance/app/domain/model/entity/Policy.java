package com.insurance.app.domain.model.entity;

import com.insurance.app.domain.exception.PolicyNotActiveException;
import com.insurance.app.domain.exception.DomainException;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PolicyStatus;
import com.insurance.app.domain.model.valueobject.PolicyType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Policy {
    private Long id;
    private String policyNumber;
    private PolicyType policyType;
    private String clientId;
    private Money coverageAmount;
    private Money premium;
    private PolicyStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate cancellationDate;

    public void validateIsActive() {
        if (!isActive()) {
            throw new PolicyNotActiveException("Policy with number " + policyNumber + " is not active");
        }
    }

    public void suspend() {
        this.status = PolicyStatus.SUSPENDED;
    }

    public void cancel() {
        if (this.status == PolicyStatus.CANCELLED) {
            throw new DomainException("Policy is already cancelled");
        }
        this.status = PolicyStatus.CANCELLED;
        this.cancellationDate = LocalDate.now();
    }

    public void renew(LocalDate newEndDate) {
        if (this.status != PolicyStatus.ACTIVE && this.status != PolicyStatus.EXPIRED) {
            throw new DomainException("Policy must be ACTIVE or EXPIRED to be renewed");
        }
        this.endDate = newEndDate;
    }

    public boolean isActive() {
        return PolicyStatus.ACTIVE.equals(this.status);
    }
}
