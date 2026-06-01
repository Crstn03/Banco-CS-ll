package com.insurance.app.adapter.in.web;

import com.insurance.app.application.dto.request.LoginRequest;
import com.insurance.app.application.dto.response.ApiResponse;
import com.insurance.app.application.dto.response.AuthResponse;
import com.insurance.app.application.port.input.AuthInputPort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthInputPort authInputPort;

    /**
     * POST /api/auth/login
     * Autenticar usuario y obtener token JWT.
     * Acceso público (no requiere autenticación).
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request) {
        AuthResponse response = authInputPort.login(request);
        return ResponseEntity.ok(ApiResponse.ok("Login exitoso", response));
    }
}
