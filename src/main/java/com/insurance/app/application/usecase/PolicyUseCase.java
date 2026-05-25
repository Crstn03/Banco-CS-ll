package com.insurance.app.application.usecase;

import com.insurance.app.application.dto.request.AuditLogRequest;
import com.insurance.app.application.dto.request.CreatePolicyRequest;
import com.insurance.app.application.dto.response.PolicyResponse;
import com.insurance.app.application.port.input.PolicyInputPort;
import com.insurance.app.application.port.output.AuditLogOutputPort;
import com.insurance.app.domain.exception.ResourceNotFoundException;
import com.insurance.app.domain.model.entity.Policy;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PolicyStatus;
import com.insurance.app.domain.repository.PolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PolicyUseCase implements PolicyInputPort {

    private final PolicyRepository policyRepository;
    private final AuditLogOutputPort auditLogOutputPort;

    @Override
    public PolicyResponse createPolicy(CreatePolicyRequest request) {
        String policyNumber = "POL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        while (policyRepository.existsByPolicyNumber(policyNumber)) {
            policyNumber = "POL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }

        Policy policy = Policy.builder()
                .policyNumber(policyNumber)
                .policyType(request.getPolicyType())
                .clientId(request.getClientId())
                .coverageAmount(Money.of(request.getCoverageAmount(), request.getCurrency()))
                .premium(Money.of(request.getPremiumAmount(), request.getCurrency()))
                .status(PolicyStatus.ACTIVE)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .build();

        Policy savedPolicy = policyRepository.save(policy);

        triggerAuditLog("CREATE_POLICY", savedPolicy.getPolicyNumber(), Map.of(
                "policyType", savedPolicy.getPolicyType().name(),
                "clientId", savedPolicy.getClientId(),
                "coverage", savedPolicy.getCoverageAmount().toString(),
                "premium", savedPolicy.getPremium().toString()
        ));

        return mapToResponse(savedPolicy);
    }

    @Override
    public PolicyResponse getPolicyByNumber(String policyNumber) {
        Policy policy = policyRepository.findByPolicyNumber(policyNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with number: " + policyNumber));
        return mapToResponse(policy);
    }

    @Override
    public List<PolicyResponse> getPoliciesByClient(String clientId) {
        return policyRepository.findByClientId(clientId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PolicyResponse cancelPolicy(Long policyId) {
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with ID: " + policyId));

        policy.cancel();
        Policy savedPolicy = policyRepository.save(policy);

        triggerAuditLog("CANCEL_POLICY", savedPolicy.getPolicyNumber(), Map.of(
                "policyId", savedPolicy.getId().toString(),
                "cancellationDate", savedPolicy.getCancellationDate().toString()
        ));

        return mapToResponse(savedPolicy);
    }

    private PolicyResponse mapToResponse(Policy policy) {
        return PolicyResponse.builder()
                .id(policy.getId())
                .policyNumber(policy.getPolicyNumber())
                .policyType(policy.getPolicyType())
                .clientId(policy.getClientId())
                .coverageAmount(policy.getCoverageAmount().getAmount())
                .coverageCurrency(policy.getCoverageAmount().getCurrency())
                .premium(policy.getPremium().getAmount())
                .premiumCurrency(policy.getPremium().getCurrency())
                .status(policy.getStatus())
                .startDate(policy.getStartDate())
                .endDate(policy.getEndDate())
                .cancellationDate(policy.getCancellationDate())
                .build();
    }

    private void triggerAuditLog(String operationType, String affectedProductId, Map<String, Object> details) {
        Long userId = null;
        String userRole = null;
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            // We will safely extract the username as the principal or if it's a string, use it.
            // If it's a custom details class or mapper, we will retrieve from authentication details.
            // Let's use custom principal or extract name
            if (principal instanceof String) {
                userRole = authentication.getAuthorities().toString();
            } else {
                // We'll define a CustomUserDetails structure later or handle class cast
                try {
                    // reflection or type check
                    java.lang.reflect.Method getUserIdMethod = principal.getClass().getMethod("getUserId");
                    userId = (Long) getUserIdMethod.invoke(principal);
                    java.lang.reflect.Method getRoleMethod = principal.getClass().getMethod("getRole");
                    userRole = (String) getRoleMethod.invoke(principal);
                } catch (Exception e) {
                    userRole = authentication.getAuthorities().toString();
                }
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
