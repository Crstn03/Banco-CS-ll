package com.insurance.app.application.usecase;

import com.insurance.app.application.dto.request.AuditLogRequest;
import com.insurance.app.application.port.output.AuditLogOutputPort;
import com.insurance.app.config.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Helper compartido que extrae el contexto de autenticación del SecurityContext
 * y lo registra en el AuditLog. Centraliza la lógica que antes estaba duplicada
 * en UserUseCase, ClaimUseCase, PolicyUseCase y PaymentUseCase.
 */
@Component
@RequiredArgsConstructor
public class AuditLogHelper {

    private final AuditLogOutputPort auditLogOutputPort;

    public void log(String operationType, String affectedProductId, Map<String, Object> details) {
        Long userId = null;
        String userRole = null;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof CustomUserDetails customUserDetails) {
                // Cast directo: seguro, eficiente, sin reflexión
                userId = customUserDetails.getUserId();
                userRole = customUserDetails.getRole();
            } else if (principal instanceof String) {
                // Caso anónimo/básico: el principal es directamente el username
                userRole = authentication.getAuthorities().toString();
            }
        }

        auditLogOutputPort.log(AuditLogRequest.builder()
                .operationType(operationType)
                .operationDateTime(LocalDateTime.now())
                .userId(userId)
                .userRole(userRole)
                .affectedProductId(affectedProductId)
                .details(details)
                .build());
    }
}
