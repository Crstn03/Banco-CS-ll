package com.insurance.app.application.dto.response;

import com.insurance.app.domain.model.valueobject.PolicyStatus;
import com.insurance.app.domain.model.valueobject.PolicyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicyResponse {
    private Long id;
    private String policyNumber;
    private PolicyType policyType;
    private String clientId;
    private BigDecimal coverageAmount;
    private String coverageCurrency;
    private BigDecimal premium;
    private String premiumCurrency;
    private PolicyStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate cancellationDate;
}
