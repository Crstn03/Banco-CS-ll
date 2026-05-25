package com.insurance.app.domain.service;

import com.insurance.app.domain.model.entity.Policy;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PaymentStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentDomainService {

    private final BigDecimal approvalThreshold;

    public PaymentDomainService(@Value("${app.claim.approval.threshold:5000000.00}") BigDecimal approvalThreshold) {
        this.approvalThreshold = approvalThreshold;
    }

    public boolean requiresApproval(Money amount) {
        return amount.getAmount().compareTo(approvalThreshold) > 0;
    }

    public PaymentStatus determineInitialStatus(Money amount) {
        return requiresApproval(amount) ? PaymentStatus.PENDING_APPROVAL : PaymentStatus.PROCESSED;
    }

    public void executePayment(Policy policy, Money amount) {
        policy.validateIsActive();
        // valida que el monto sea positivo
        if (!amount.isPositive()) {
            throw new IllegalArgumentException("Payment amount must be positive");
        }
        // registrar pago (no modifica balance aquí, solo valida estado de la póliza)
    }
}
