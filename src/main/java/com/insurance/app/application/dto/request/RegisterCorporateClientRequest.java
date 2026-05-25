package com.insurance.app.application.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterCorporateClientRequest {
    @NotBlank(message = "Company name cannot be blank")
    private String companyName;

    @NotBlank(message = "Tax ID (NIT) cannot be blank")
    private String taxId;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone cannot be blank")
    private String phone;

    @NotBlank(message = "Address cannot be blank")
    private String address;

    @NotBlank(message = "Legal representative ID cannot be blank")
    private String legalRepresentativeId;

    @NotBlank(message = "Industry cannot be blank")
    private String industry;

    @NotBlank(message = "Username cannot be blank")
    private String username;

    @NotBlank(message = "Password cannot be blank")
    private String password;
}
