package com.insurance.app.application.port.output;

import com.insurance.app.application.dto.request.AuditLogRequest;

public interface AuditLogOutputPort {
    void log(AuditLogRequest logRequest);
}
