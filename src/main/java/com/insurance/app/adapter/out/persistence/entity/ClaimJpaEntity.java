package com.insurance.app.adapter.out.persistence.entity;

import com.insurance.app.domain.model.valueobject.ClaimStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "claims")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClaimJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String claimNumber;

    @Column(nullable = false)
    private Long policyId;

    @Column(nullable = false)
    private String clientId;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal claimedAmount;

    @Column(precision = 19, scale = 4)
    private BigDecimal approvedAmount;

    @Column(length = 3, nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClaimStatus status;

    private LocalDateTime submittedAt;
    private LocalDateTime resolvedAt;

    @Column(length = 1000)
    private String description;

    private Long auditorId;
}
