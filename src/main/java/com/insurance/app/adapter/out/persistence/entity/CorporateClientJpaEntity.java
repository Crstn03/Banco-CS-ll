package com.insurance.app.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "corporate_clients")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CorporateClientJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String companyName;

    @Column(unique = true, nullable = false)
    private String taxId;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String legalRepresentativeId;

    @Column(nullable = false)
    private String industry;
}
