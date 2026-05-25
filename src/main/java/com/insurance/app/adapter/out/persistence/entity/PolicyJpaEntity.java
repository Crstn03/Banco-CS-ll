package com.insurance.app.adapter.out.persistence.entity;

import com.insurance.app.domain.model.valueobject.PolicyStatus;
import com.insurance.app.domain.model.valueobject.PolicyType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "policies")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PolicyJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String policyNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PolicyType policyType;

    @Column(nullable = false)
    private String clientId;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal coverageAmount;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal premiumAmount;

    @Column(length = 3, nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PolicyStatus status;

    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate cancellationDate;
}
