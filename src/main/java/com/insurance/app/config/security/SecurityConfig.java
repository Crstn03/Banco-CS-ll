package com.insurance.app.config.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**", "/api/users/register/**").permitAll()
                        
                        // Policies
                        .requestMatchers(HttpMethod.POST, "/api/policies/").hasAnyRole("AGENT_EMPLOYEE", "UNDERWRITER_EMPLOYEE")
                        .requestMatchers(HttpMethod.PUT, "/api/policies/*/cancel").hasAnyRole("UNDERWRITER_EMPLOYEE", "INTERNAL_AUDITOR")
                        .requestMatchers("/api/policies/**").hasAnyRole("AGENT_EMPLOYEE", "UNDERWRITER_EMPLOYEE", "INDIVIDUAL_CLIENT", "CORPORATE_CLIENT", "INTERNAL_AUDITOR")
                        
                        // Claims
                        .requestMatchers("/api/claims/*/approve", "/api/claims/*/reject", "/api/claims/*/review").hasRole("INTERNAL_AUDITOR")
                        .requestMatchers(HttpMethod.POST, "/api/claims/").hasAnyRole("INDIVIDUAL_CLIENT", "CORPORATE_CLIENT", "AGENT_EMPLOYEE")
                        .requestMatchers("/api/claims/**").hasAnyRole("INTERNAL_AUDITOR", "AGENT_EMPLOYEE", "INDIVIDUAL_CLIENT", "CORPORATE_CLIENT")
                        
                        // Payments
                        .requestMatchers("/api/payments/*/approve", "/api/payments/*/reject").hasRole("CORPORATE_MANAGER")
                        .requestMatchers(HttpMethod.POST, "/api/payments/").hasAnyRole("CORPORATE_EMPLOYEE", "CORPORATE_MANAGER", "INDIVIDUAL_CLIENT")
                        .requestMatchers("/api/payments/pending").hasAnyRole("CORPORATE_MANAGER", "INTERNAL_AUDITOR")
                        .requestMatchers("/api/payments/**").hasAnyRole("CORPORATE_MANAGER", "CORPORATE_EMPLOYEE", "INTERNAL_AUDITOR", "INDIVIDUAL_CLIENT")
                        
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
