package com.insurance.app.adapter.in.web;

import com.insurance.app.application.dto.request.CreatePolicyRequest;
import com.insurance.app.application.dto.response.ApiResponse;
import com.insurance.app.application.dto.response.PolicyResponse;
import com.insurance.app.application.port.input.PolicyInputPort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyInputPort policyInputPort;

    /**
     * POST /api/policies/
     * Crear una nueva póliza.
     * Roles: AGENT_EMPLOYEE, UNDERWRITER_EMPLOYEE
     */
    @PostMapping
    public ResponseEntity<ApiResponse<PolicyResponse>> createPolicy(
            @Valid @RequestBody CreatePolicyRequest request) {
        PolicyResponse response = policyInputPort.createPolicy(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Póliza creada exitosamente", response));
    }

    /**
     * GET /api/policies/number/{policyNumber}
     * Obtener una póliza por su número.
     * Roles: AGENT_EMPLOYEE, UNDERWRITER_EMPLOYEE, INDIVIDUAL_CLIENT, CORPORATE_CLIENT, INTERNAL_AUDITOR
     */
    @GetMapping("/number/{policyNumber}")
    public ResponseEntity<ApiResponse<PolicyResponse>> getPolicyByNumber(
            @PathVariable String policyNumber) {
        PolicyResponse response = policyInputPort.getPolicyByNumber(policyNumber);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * GET /api/policies/client/{clientId}
     * Obtener todas las pólizas de un cliente.
     * Roles: AGENT_EMPLOYEE, UNDERWRITER_EMPLOYEE, INDIVIDUAL_CLIENT, CORPORATE_CLIENT, INTERNAL_AUDITOR
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<ApiResponse<List<PolicyResponse>>> getPoliciesByClient(
            @PathVariable String clientId) {
        List<PolicyResponse> response = policyInputPort.getPoliciesByClient(clientId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * PUT /api/policies/{policyId}/cancel
     * Cancelar una póliza activa.
     * Roles: UNDERWRITER_EMPLOYEE, INTERNAL_AUDITOR
     */
    @PutMapping("/{policyId}/cancel")
    public ResponseEntity<ApiResponse<PolicyResponse>> cancelPolicy(
            @PathVariable Long policyId) {
        PolicyResponse response = policyInputPort.cancelPolicy(policyId);
        return ResponseEntity.ok(ApiResponse.ok("Póliza cancelada exitosamente", response));
    }
}
