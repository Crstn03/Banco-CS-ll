package com.insurance.app.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CorporateClientResponse {
    private Long id;
    private String companyName;
    private String taxId;
    private String email;
    private String phone;
    private String address;
    private String legalRepresentativeId;
    private String industry;
}
