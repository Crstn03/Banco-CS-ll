package com.insurance.app.application.usecase;

import com.insurance.app.application.dto.request.AuditLogRequest;
import com.insurance.app.application.dto.request.RegisterCorporateClientRequest;
import com.insurance.app.application.dto.request.RegisterIndividualClientRequest;
import com.insurance.app.application.dto.response.CorporateClientResponse;
import com.insurance.app.application.dto.response.IndividualClientResponse;
import com.insurance.app.application.dto.response.UserResponse;
import com.insurance.app.application.port.input.UserInputPort;
import com.insurance.app.application.port.output.AuditLogOutputPort;
import com.insurance.app.domain.exception.DuplicateClientException;
import com.insurance.app.domain.exception.ResourceNotFoundException;
import com.insurance.app.domain.model.entity.CorporateClient;
import com.insurance.app.domain.model.entity.IndividualClient;
import com.insurance.app.domain.model.entity.User;
import com.insurance.app.domain.model.valueobject.UserRole;
import com.insurance.app.domain.model.valueobject.UserStatus;
import com.insurance.app.domain.repository.CorporateClientRepository;
import com.insurance.app.domain.repository.IndividualClientRepository;
import com.insurance.app.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserUseCase implements UserInputPort {

    private final UserRepository userRepository;
    private final IndividualClientRepository individualClientRepository;
    private final CorporateClientRepository corporateClientRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditLogOutputPort auditLogOutputPort;

    @Override
    public IndividualClientResponse registerIndividualClient(RegisterIndividualClientRequest request) {
        if (individualClientRepository.existsByIdentificationNumber(request.getIdentificationNumber()) ||
                userRepository.existsByIdentificationNumber(request.getIdentificationNumber())) {
            throw new DuplicateClientException("Client already registered with identification number: " + request.getIdentificationNumber());
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateClientException("Username already taken: " + request.getUsername());
        }

        IndividualClient client = IndividualClient.builder()
                .fullName(request.getFullName())
                .identificationNumber(request.getIdentificationNumber())
                .email(request.getEmail())
                .phone(request.getPhone())
                .birthDate(request.getBirthDate())
                .address(request.getAddress())
                .occupation(request.getOccupation())
                .build();

        client.validateRequiredFields();

        IndividualClient savedClient = individualClientRepository.save(client);

        User user = User.builder()
                .relatedEntityId(savedClient.getId().toString())
                .fullName(savedClient.getFullName())
                .identificationNumber(savedClient.getIdentificationNumber())
                .email(savedClient.getEmail())
                .phone(savedClient.getPhone())
                .birthDate(savedClient.getBirthDate())
                .address(savedClient.getAddress())
                .role(UserRole.INDIVIDUAL_CLIENT)
                .status(UserStatus.ACTIVE)
                .username(request.getUsername())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .build();

        user.validateIsAdult();

        User savedUser = userRepository.save(user);

        triggerAuditLog("REGISTER_INDIVIDUAL_CLIENT", savedClient.getId().toString(), Map.of(
                "username", savedUser.getUsername(),
                "clientId", savedClient.getId().toString()
        ));

        return mapToIndividualResponse(savedClient);
    }

    @Override
    public CorporateClientResponse registerCorporateClient(RegisterCorporateClientRequest request) {
        if (corporateClientRepository.existsByTaxId(request.getTaxId()) ||
                userRepository.existsByIdentificationNumber(request.getTaxId())) {
            throw new DuplicateClientException("Corporate client already registered with Tax ID (NIT): " + request.getTaxId());
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateClientException("Username already taken: " + request.getUsername());
        }

        CorporateClient client = CorporateClient.builder()
                .companyName(request.getCompanyName())
                .taxId(request.getTaxId())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .legalRepresentativeId(request.getLegalRepresentativeId())
                .industry(request.getIndustry())
                .build();

        client.validateRequiredFields();

        CorporateClient savedClient = corporateClientRepository.save(client);

        User user = User.builder()
                .relatedEntityId(savedClient.getId().toString())
                .fullName(savedClient.getCompanyName())
                .identificationNumber(savedClient.getTaxId())
                .email(savedClient.getEmail())
                .phone(savedClient.getPhone())
                .address(savedClient.getAddress())
                .role(UserRole.CORPORATE_CLIENT)
                .status(UserStatus.ACTIVE)
                .username(request.getUsername())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        triggerAuditLog("REGISTER_CORPORATE_CLIENT", savedClient.getId().toString(), Map.of(
                "username", savedUser.getUsername(),
                "clientId", savedClient.getId().toString()
        ));

        return mapToCorporateResponse(savedClient);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
        return mapToUserResponse(user);
    }

    private IndividualClientResponse mapToIndividualResponse(IndividualClient client) {
        return IndividualClientResponse.builder()
                .id(client.getId())
                .fullName(client.getFullName())
                .identificationNumber(client.getIdentificationNumber())
                .email(client.getEmail())
                .phone(client.getPhone())
                .birthDate(client.getBirthDate())
                .address(client.getAddress())
                .occupation(client.getOccupation())
                .build();
    }

    private CorporateClientResponse mapToCorporateResponse(CorporateClient client) {
        return CorporateClientResponse.builder()
                .id(client.getId())
                .companyName(client.getCompanyName())
                .taxId(client.getTaxId())
                .email(client.getEmail())
                .phone(client.getPhone())
                .address(client.getAddress())
                .legalRepresentativeId(client.getLegalRepresentativeId())
                .industry(client.getIndustry())
                .build();
    }

    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .relatedEntityId(user.getRelatedEntityId())
                .fullName(user.getFullName())
                .identificationNumber(user.getIdentificationNumber())
                .email(user.getEmail())
                .phone(user.getPhone())
                .birthDate(user.getBirthDate())
                .address(user.getAddress())
                .role(user.getRole())
                .status(user.getStatus())
                .username(user.getUsername())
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
