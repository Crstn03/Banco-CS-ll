package com.insurance.app.application.port.input;

import com.insurance.app.application.dto.request.LoginRequest;
import com.insurance.app.application.dto.response.AuthResponse;

public interface AuthInputPort {
    AuthResponse login(LoginRequest request);
}
