package com.insurance.app.config.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomUserDetails {
    private final Long userId;
    private final String username;
    private final String role;
}
