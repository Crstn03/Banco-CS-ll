package com.insurance.app.adapter.in.web;

import com.insurance.app.application.dto.request.RegisterCorporateClientRequest;
import com.insurance.app.application.dto.request.RegisterIndividualClientRequest;
import com.insurance.app.application.dto.response.ApiResponse;
import com.insurance.app.application.dto.response.CorporateClientResponse;
import com.insurance.app.application.dto.response.IndividualClientResponse;
import com.insurance.app.application.dto.response.UserResponse;
import com.insurance.app.application.port.input.UserInputPort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserInputPort userInputPort;

    /**
     * POST /api/users/register/individual
     * Registrar un nuevo cliente individual.
     * Acceso público.
     */
    @PostMapping("/register/individual")
    public ResponseEntity<ApiResponse<IndividualClientResponse>> registerIndividualClient(
            @Valid @RequestBody RegisterIndividualClientRequest request) {
        IndividualClientResponse response = userInputPort.registerIndividualClient(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Cliente individual registrado exitosamente", response));
    }

    /**
     * POST /api/users/register/corporate
     * Registrar un nuevo cliente corporativo.
     * Acceso público.
     */
    @PostMapping("/register/corporate")
    public ResponseEntity<ApiResponse<CorporateClientResponse>> registerCorporateClient(
            @Valid @RequestBody RegisterCorporateClientRequest request) {
        CorporateClientResponse response = userInputPort.registerCorporateClient(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Cliente corporativo registrado exitosamente", response));
    }

    /**
     * GET /api/users/{id}
     * Obtener información de un usuario por ID.
     * Requiere autenticación.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        UserResponse response = userInputPort.getUserById(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
