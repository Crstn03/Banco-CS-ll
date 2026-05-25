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
public class ApproveClaimRequest {
    @NotNull(message = "Approved amount is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Approved amount must be zero or positive")
    private BigDecimal approvedAmount;

    @NotBlank(message = "Currency cannot be blank")
    private String currency;
}
