package com.insurance.app.application.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateClaimRequest {
    @NotBlank(message = "Policy number cannot be blank")
    private String policyNumber;

    @NotBlank(message = "Client ID cannot be blank")
    private String clientId;

    @NotNull(message = "Claimed amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Claimed amount must be positive")
    private BigDecimal claimedAmount;

    @NotBlank(message = "Currency cannot be blank")
    private String currency;

    @NotBlank(message = "Description cannot be blank")
    private String description;
}
