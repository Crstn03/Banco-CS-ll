package com.insurance.app.application.dto.response;

import com.insurance.app.domain.model.valueobject.ClaimStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimResponse {
    private Long id;
    private String claimNumber;
    private Long policyId;
    private String clientId;
    private BigDecimal claimedAmount;
    private String claimedCurrency;
    private BigDecimal approvedAmount;
    private String approvedCurrency;
    private ClaimStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime resolvedAt;
    private String description;
    private Long auditorId;
}
