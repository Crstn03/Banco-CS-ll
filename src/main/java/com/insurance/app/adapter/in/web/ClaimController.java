package com.insurance.app.adapter.in.web;

import com.insurance.app.application.dto.request.ApproveClaimRequest;
import com.insurance.app.application.dto.request.CreateClaimRequest;
import com.insurance.app.application.dto.response.ApiResponse;
import com.insurance.app.application.dto.response.ClaimResponse;
import com.insurance.app.application.port.input.ClaimInputPort;
import com.insurance.app.config.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimInputPort claimInputPort;
    private final JwtService jwtService;

    /**
     * POST /api/claims/
     * Presentar un nuevo reclamo.
     * Roles: INDIVIDUAL_CLIENT, CORPORATE_CLIENT, AGENT_EMPLOYEE
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ClaimResponse>> submitClaim(
            @Valid @RequestBody CreateClaimRequest request) {
        ClaimResponse response = claimInputPort.submitClaim(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Reclamo presentado exitosamente", response));
    }

    /**
     * GET /api/claims/{claimId}
     * Obtener un reclamo por ID.
     * Roles: INTERNAL_AUDITOR, AGENT_EMPLOYEE, INDIVIDUAL_CLIENT, CORPORATE_CLIENT
     */
    @GetMapping("/{claimId}")
    public ResponseEntity<ApiResponse<ClaimResponse>> getClaimById(@PathVariable Long claimId) {
        ClaimResponse response = claimInputPort.getClaimById(claimId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * GET /api/claims/client/{clientId}
     * Obtener todos los reclamos de un cliente.
     * Roles: INTERNAL_AUDITOR, AGENT_EMPLOYEE, INDIVIDUAL_CLIENT, CORPORATE_CLIENT
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<ApiResponse<List<ClaimResponse>>> getClaimsByClient(
            @PathVariable String clientId) {
        List<ClaimResponse> response = claimInputPort.getClaimsByClient(clientId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * PUT /api/claims/{claimId}/review
     * Poner un reclamo en revisión.
     * Roles: INTERNAL_AUDITOR
     * Extrae el ID del auditor desde el token JWT.
     */
    @PutMapping("/{claimId}/review")
    public ResponseEntity<ApiResponse<ClaimResponse>> reviewClaim(
            @PathVariable Long claimId,
            HttpServletRequest httpRequest) {
        Long auditorId = extractUserIdFromRequest(httpRequest);
        ClaimResponse response = claimInputPort.reviewClaim(claimId, auditorId);
        return ResponseEntity.ok(ApiResponse.ok("Reclamo en revisión", response));
    }

    /**
     * PUT /api/claims/{claimId}/approve
     * Aprobar un reclamo.
     * Roles: INTERNAL_AUDITOR
     * Extrae el ID del auditor desde el token JWT.
     */
    @PutMapping("/{claimId}/approve")
    public ResponseEntity<ApiResponse<ClaimResponse>> approveClaim(
            @PathVariable Long claimId,
            @Valid @RequestBody ApproveClaimRequest request,
            HttpServletRequest httpRequest) {
        Long auditorId = extractUserIdFromRequest(httpRequest);
        ClaimResponse response = claimInputPort.approveClaim(claimId, request, auditorId);
        return ResponseEntity.ok(ApiResponse.ok("Reclamo aprobado exitosamente", response));
    }

    /**
     * PUT /api/claims/{claimId}/reject
     * Rechazar un reclamo.
     * Roles: INTERNAL_AUDITOR
     * Extrae el ID del auditor desde el token JWT.
     */
    @PutMapping("/{claimId}/reject")
    public ResponseEntity<ApiResponse<ClaimResponse>> rejectClaim(
            @PathVariable Long claimId,
            HttpServletRequest httpRequest) {
        Long auditorId = extractUserIdFromRequest(httpRequest);
        ClaimResponse response = claimInputPort.rejectClaim(claimId, auditorId);
        return ResponseEntity.ok(ApiResponse.ok("Reclamo rechazado", response));
    }

    // -------------------------------------------------------------------------
    // Método auxiliar: extrae el userId del token JWT en el header Authorization
    // -------------------------------------------------------------------------
    private Long extractUserIdFromRequest(HttpServletRequest httpRequest) {
        String authHeader = httpRequest.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Token de autorización no encontrado");
        }
        String token = authHeader.substring(7);
        String userIdStr = jwtService.extractUserId(token);
        return Long.parseLong(userIdStr);
    }
}
