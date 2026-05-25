package com.insurance.app.application.usecase;

import com.insurance.app.application.dto.request.AuditLogRequest;
import com.insurance.app.application.dto.request.ProcessPaymentRequest;
import com.insurance.app.application.dto.response.PaymentResponse;
import com.insurance.app.application.port.input.PaymentInputPort;
import com.insurance.app.application.port.output.AuditLogOutputPort;
import com.insurance.app.domain.exception.ResourceNotFoundException;
import com.insurance.app.domain.model.entity.Payment;
import com.insurance.app.domain.model.entity.Policy;
import com.insurance.app.domain.model.valueobject.Money;
import com.insurance.app.domain.model.valueobject.PaymentStatus;
import com.insurance.app.domain.repository.PaymentRepository;
import com.insurance.app.domain.repository.PolicyRepository;
import com.insurance.app.domain.service.PaymentDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentInputPort {

    private final PaymentRepository paymentRepository;
    private final PolicyRepository policyRepository;
    private final PaymentDomainService paymentDomainService;
    private final AuditLogOutputPort auditLogOutputPort;

    @Value("${app.claim.expiration.minutes:120}")
    private int expirationMinutes;

    @Override
    public PaymentResponse createPayment(ProcessPaymentRequest request, Long creatorUserId) {
        Policy policy = policyRepository.findByPolicyNumber(request.getPolicyNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Policy not found with number: " + request.getPolicyNumber()));

        Money amount = Money.of(request.getAmount(), request.getCurrency());
        PaymentStatus initialStatus = paymentDomainService.determineInitialStatus(amount);

        if (initialStatus == PaymentStatus.PROCESSED) {
            paymentDomainService.executePayment(policy, amount);
        } else {
            policy.validateIsActive();
        }

        Payment payment = Payment.builder()
                .policyNumber(policy.getPolicyNumber())
                .amount(amount)
                .createdAt(LocalDateTime.now())
                .status(initialStatus)
                .creatorUserId(creatorUserId)
                .build();

        if (initialStatus == PaymentStatus.PROCESSED) {
            payment.setProcessedAt(LocalDateTime.now());
        }

        Payment savedPayment = paymentRepository.save(payment);

        triggerAuditLog("CREATE_PAYMENT", savedPayment.getPolicyNumber(), Map.of(
                "paymentId", savedPayment.getId().toString(),
                "status", savedPayment.getStatus().name(),
                "amount", savedPayment.getAmount().toString()
        ));

        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse approvePayment(Long paymentId, Long managerId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with ID: " + paymentId));

        payment.process(managerId);
        Payment savedPayment = paymentRepository.save(payment);

        triggerAuditLog("APPROVE_PAYMENT", savedPayment.getPolicyNumber(), Map.of(
                "paymentId", savedPayment.getId().toString(),
                "approverId", managerId.toString()
        ));

        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse rejectPayment(Long paymentId, Long managerId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with ID: " + paymentId));

        payment.reject(managerId);
        Payment savedPayment = paymentRepository.save(payment);

        triggerAuditLog("REJECT_PAYMENT", savedPayment.getPolicyNumber(), Map.of(
                "paymentId", savedPayment.getId().toString(),
                "approverId", managerId.toString()
        ));

        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse getPaymentById(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with ID: " + paymentId));
        return mapToResponse(payment);
    }

    @Override
    public List<PaymentResponse> getPendingPayments() {
        return paymentRepository.findByStatus(PaymentStatus.PENDING_APPROVAL).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void processExpiredPayments() {
        List<Payment> expiredPayments = paymentRepository.findPendingExpired(expirationMinutes);
        for (Payment payment : expiredPayments) {
            try {
                payment.expire();
                paymentRepository.save(payment);
                triggerAuditLog("EXPIRE_PAYMENT", payment.getPolicyNumber(), Map.of(
                        "paymentId", payment.getId().toString()
                ));
            } catch (Exception ignored) {
            }
        }
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .policyNumber(payment.getPolicyNumber())
                .amount(payment.getAmount().getAmount())
                .currency(payment.getAmount().getCurrency())
                .createdAt(payment.getCreatedAt())
                .processedAt(payment.getProcessedAt())
                .status(payment.getStatus())
                .creatorUserId(payment.getCreatorUserId())
                .approverUserId(payment.getApproverUserId())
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
