package com.insurance.app.domain.service;

import com.insurance.app.domain.exception.InsufficientCoverageException;
import com.insurance.app.domain.model.entity.Claim;
import com.insurance.app.domain.model.entity.Policy;
import org.springframework.stereotype.Service;

@Service
public class ClaimDomainService {
    public void processClaimPayout(Claim claim, Policy policy) {
        // Valida que la póliza esté activa
        policy.validateIsActive();
        // Valida que el claim pertenezca a esa póliza
        if (!claim.getPolicyId().equals(policy.getId())) {
            throw new IllegalArgumentException("Claim does not belong to the given policy");
        }
        // Valida que approvedAmount no supere coverageAmount de la póliza
        if (!policy.getCoverageAmount().isGreaterThanOrEqual(claim.getApprovedAmount())) {
            throw new InsufficientCoverageException("Approved claim amount exceeds policy coverage");
        }
        claim.markPaid();
    }
}
