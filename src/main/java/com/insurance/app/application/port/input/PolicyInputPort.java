package com.insurance.app.application.port.input;

import com.insurance.app.application.dto.request.CreatePolicyRequest;
import com.insurance.app.application.dto.response.PolicyResponse;

import java.util.List;

public interface PolicyInputPort {
    PolicyResponse createPolicy(CreatePolicyRequest request);
    PolicyResponse getPolicyByNumber(String policyNumber);
    List<PolicyResponse> getPoliciesByClient(String clientId);
    PolicyResponse cancelPolicy(Long policyId);
}
