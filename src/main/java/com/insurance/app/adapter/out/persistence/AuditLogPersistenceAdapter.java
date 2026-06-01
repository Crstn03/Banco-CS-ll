package com.insurance.app.adapter.out.persistence;

import com.insurance.app.adapter.out.persistence.entity.AuditLogJpaEntity;
import com.insurance.app.adapter.out.persistence.repository.AuditLogJpaRepository;
import com.insurance.app.application.dto.request.AuditLogRequest;
import com.insurance.app.application.port.output.AuditLogOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AuditLogPersistenceAdapter implements AuditLogOutputPort {

    private final AuditLogJpaRepository auditLogJpaRepository;

    @Override
    public void log(AuditLogRequest logRequest) {
        if (logRequest == null) {
            return;
        }
        AuditLogJpaEntity jpaEntity = AuditLogJpaEntity.builder()
                .operationType(logRequest.getOperationType())
                .operationDateTime(logRequest.getOperationDateTime())
                .userId(logRequest.getUserId())
                .userRole(logRequest.getUserRole())
                .affectedProductId(logRequest.getAffectedProductId())
                .details(logRequest.getDetails())
                .build();
        auditLogJpaRepository.save(jpaEntity);
    }
}
