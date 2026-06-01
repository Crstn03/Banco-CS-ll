package com.insurance.app.adapter.in.web;

import com.insurance.app.application.dto.request.ProcessPaymentRequest;
import com.insurance.app.application.dto.response.ApiResponse;
import com.insurance.app.application.dto.response.PaymentResponse;
import com.insurance.app.application.port.input.PaymentInputPort;
import com.insurance.app.config.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentInputPort paymentInputPort;
    private final JwtService jwtService;

    /**
     * POST /api/payments/
     * Crear un nuevo pago (prima de póliza).
     * Roles: CORPORATE_EMPLOYEE, CORPORATE_MANAGER, INDIVIDUAL_CLIENT
     * Extrae el ID del creador desde el token JWT.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> createPayment(
            @Valid @RequestBody ProcessPaymentRequest request,
            HttpServletRequest httpRequest) {
        Long creatorUserId = extractUserIdFromRequest(httpRequest);
        PaymentResponse response = paymentInputPort.createPayment(request, creatorUserId);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Pago creado exitosamente", response));
    }

    /**
     * GET /api/payments/{paymentId}
     * Obtener un pago por ID.
     * Roles: CORPORATE_MANAGER, CORPORATE_EMPLOYEE, INTERNAL_AUDITOR, INDIVIDUAL_CLIENT
     */
    @GetMapping("/{paymentId}")
    public ResponseEntity<ApiResponse<PaymentResponse>> getPaymentById(
            @PathVariable Long paymentId) {
        PaymentResponse response = paymentInputPort.getPaymentById(paymentId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * GET /api/payments/pending
     * Listar todos los pagos pendientes de aprobación.
     * Roles: CORPORATE_MANAGER, INTERNAL_AUDITOR
     */
    @GetMapping("/pending")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getPendingPayments() {
        List<PaymentResponse> response = paymentInputPort.getPendingPayments();
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    /**
     * PUT /api/payments/{paymentId}/approve
     * Aprobar un pago pendiente.
     * Roles: CORPORATE_MANAGER
     * Extrae el ID del manager desde el token JWT.
     */
    @PutMapping("/{paymentId}/approve")
    public ResponseEntity<ApiResponse<PaymentResponse>> approvePayment(
            @PathVariable Long paymentId,
            HttpServletRequest httpRequest) {
        Long managerId = extractUserIdFromRequest(httpRequest);
        PaymentResponse response = paymentInputPort.approvePayment(paymentId, managerId);
        return ResponseEntity.ok(ApiResponse.ok("Pago aprobado exitosamente", response));
    }

    /**
     * PUT /api/payments/{paymentId}/reject
     * Rechazar un pago pendiente.
     * Roles: CORPORATE_MANAGER
     * Extrae el ID del manager desde el token JWT.
     */
    @PutMapping("/{paymentId}/reject")
    public ResponseEntity<ApiResponse<PaymentResponse>> rejectPayment(
            @PathVariable Long paymentId,
            HttpServletRequest httpRequest) {
        Long managerId = extractUserIdFromRequest(httpRequest);
        PaymentResponse response = paymentInputPort.rejectPayment(paymentId, managerId);
        return ResponseEntity.ok(ApiResponse.ok("Pago rechazado", response));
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
