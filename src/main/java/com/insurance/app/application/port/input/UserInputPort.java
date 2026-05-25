package com.insurance.app.application.port.input;

import com.insurance.app.application.dto.request.RegisterCorporateClientRequest;
import com.insurance.app.application.dto.request.RegisterIndividualClientRequest;
import com.insurance.app.application.dto.response.CorporateClientResponse;
import com.insurance.app.application.dto.response.IndividualClientResponse;
import com.insurance.app.application.dto.response.UserResponse;

public interface UserInputPort {
    IndividualClientResponse registerIndividualClient(RegisterIndividualClientRequest request);
    CorporateClientResponse registerCorporateClient(RegisterCorporateClientRequest request);
    UserResponse getUserById(Long id);
}
