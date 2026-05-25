package com.insurance.app.application.port.input;

import com.insurance.app.application.dto.request.ApproveClaimRequest;
import com.insurance.app.application.dto.request.CreateClaimRequest;
import com.insurance.app.application.dto.response.ClaimResponse;

import java.util.List;

public interface ClaimInputPort {
    ClaimResponse submitClaim(CreateClaimRequest request);
    ClaimResponse reviewClaim(Long claimId, Long auditorId);
    ClaimResponse approveClaim(Long claimId, ApproveClaimRequest request, Long auditorId);
    ClaimResponse rejectClaim(Long claimId, Long auditorId);
    ClaimResponse getClaimById(Long claimId);
    List<ClaimResponse> getClaimsByClient(String clientId);
}
