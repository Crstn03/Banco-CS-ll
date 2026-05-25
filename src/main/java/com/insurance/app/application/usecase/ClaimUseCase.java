package com.insurance.app.application.usecase;

import com.insurance.app.application.dto.request.ApproveClaimRequest;
import com.insurance.app.application.dto.request.AuditLogRequest;
import com.insurance.app.application.dto.request.CreateClaimRequest;
import com.insurance.app.application.dto.response.ClaimResponse;
import com.insurance.app.application.port.input.ClaimInputPort;
import com.insurance.app.application.port.output.AuditLogOutputPort;
import com.insurance.app.domain.exception.ResourceNotFoundException;
import com.insurance.app.domain.model.entity.Claim;
import com.insurance.app.domain.model.entity.Policy;
import com.insurance.app.domain.model.valueobject.ClaimStatus;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.repository.ClaimRepository;
import com.insurance.app.domain.repository.PolicyRepository;
import com.insurance.app.domain.service.ClaimDomainService;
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
public class ClaimUseCase implements ClaimInputPort {

    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;
    private final ClaimDomainService claimDomainService;
    private final AuditLogOutputPort auditLogOutputPort;

    @Override
    public ClaimResponse submitClaim(CreateClaimRequest request) {
        Policy policy = policyRepository.findByPolicyNumber(request.getPolicyNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with number: " + request.getPolicyNumber()));

        policy.validateIsActive();

        String claimNumber = "CLM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        while (claimRepository.findByClaimNumber(claimNumber).isPresent()) {
            claimNumber = "CLM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }

        Claim claim = Claim.builder()
                .claimNumber(claimNumber)
                .policyId(policy.getId())
                .clientId(request.getClientId())
                .claimedAmount(Money.of(request.getClaimedAmount(), request.getCurrency()))
                .status(ClaimStatus.SUBMITTED)
                .submittedAt(LocalDateTime.now())
                .description(request.getDescription())
                .build();

        Claim savedClaim = claimRepository.save(claim);

        triggerAuditLog("SUBMIT_CLAIM", savedClaim.getClaimNumber(), Map.of(
                "policyId", policy.getId().toString(),
                "clientId", savedClaim.getClientId(),
                "claimedAmount", savedClaim.getClaimedAmount().toString()
        ));

        return mapToResponse(savedClaim);
    }

    @Override
    public ClaimResponse reviewClaim(Long claimId, Long auditorId) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with ID: " + claimId));

        claim.startReview();
        Claim savedClaim = claimRepository.save(claim);

        return mapToResponse(savedClaim);
    }

    @Override
    public ClaimResponse approveClaim(Long claimId, ApproveClaimRequest request, Long auditorId) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with ID: " + claimId));

        Policy policy = policyRepository.findById(claim.getPolicyId())
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found for ID: " + claim.getPolicyId()));

        Money approvedAmount = Money.of(request.getApprovedAmount(), request.getCurrency());
        claim.approve(auditorId, approvedAmount);
        
        claimDomainService.processClaimPayout(claim, policy);

        Claim savedClaim = claimRepository.save(claim);
        policyRepository.save(policy);

        triggerAuditLog("APPROVE_CLAIM", savedClaim.getClaimNumber(), Map.of(
                "auditorId", auditorId.toString(),
                "approvedAmount", savedClaim.getApprovedAmount().toString()
        ));

        return mapToResponse(savedClaim);
    }

    @Override
    public ClaimResponse rejectClaim(Long claimId, Long auditorId) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with ID: " + claimId));

        claim.reject(auditorId);
        Claim savedClaim = claimRepository.save(claim);

        triggerAuditLog("REJECT_CLAIM", savedClaim.getClaimNumber(), Map.of(
                "auditorId", auditorId.toString()
        ));

        return mapToResponse(savedClaim);
    }

    @Override
    public ClaimResponse getClaimById(Long claimId) {
        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with ID: " + claimId));
        return mapToResponse(claim);
    }

    @Override
    public List<ClaimResponse> getClaimsByClient(String clientId) {
        return claimRepository.findByClientId(clientId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ClaimResponse mapToResponse(Claim claim) {
        return ClaimResponse.builder()
                .id(claim.getId())
                .claimNumber(claim.getClaimNumber())
                .policyId(claim.getPolicyId())
                .clientId(claim.getClientId())
                .claimedAmount(claim.getClaimedAmount().getAmount())
                .claimedCurrency(claim.getClaimedAmount().getCurrency())
                .approvedAmount(claim.getApprovedAmount() != null ? claim.getApprovedAmount().getAmount() : null)
                .approvedCurrency(claim.getApprovedAmount() != null ? claim.getApprovedAmount().getCurrency() : null)
                .status(claim.getStatus())
                .submittedAt(claim.getSubmittedAt())
                .resolvedAt(claim.getResolvedAt())
                .description(claim.getDescription())
                .auditorId(claim.getAuditorId())
                .build();
    }

    private void triggerAuditLog(String operationType, String affectedProductId, Map<String, Object> details) {
        Long userId = null;
        String userRole = null;
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof String) {
                userRole = authentication.getAuthorities().toString();
            } else {
                try {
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
