package com.insurance.app.application.usecase;

import com.insurance.app.application.dto.request.LoginRequest;
import com.insurance.app.application.dto.response.AuthResponse;
import com.insurance.app.application.port.input.AuthInputPort;
import com.insurance.app.config.security.JwtService;
import com.insurance.app.domain.exception.ResourceNotFoundException;
import com.insurance.app.domain.model.entity.User;
import com.insurance.app.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUseCase implements AuthInputPort {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with username: " + request.getUsername()));

        user.validateIsActive();

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(token)
                .username(user.getUsername())
                .role(user.getRole().name())
                .build();
    }
}
