package com.insurance.app.domain.model.entity;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CorporateClient {
    private Long id;
    private String companyName;
    private String taxId;
    private String email;
    private String phone;
    private String address;
    private String legalRepresentativeId;
    private String industry;

    public void validateRequiredFields() {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name is required");
        }
        if (taxId == null || taxId.trim().isEmpty()) {
            throw new IllegalArgumentException("Tax ID (NIT) is required");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone is required");
        }
        if (!phone.matches("^\\d{7,15}$")) {
            throw new IllegalArgumentException("Phone number must be between 7 and 15 digits");
        }
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address is required");
        }
        if (legalRepresentativeId == null || legalRepresentativeId.trim().isEmpty()) {
            throw new IllegalArgumentException("Legal representative ID is required");
        }
        if (industry == null || industry.trim().isEmpty()) {
            throw new IllegalArgumentException("Industry is required");
        }
    }
}
