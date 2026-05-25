package com.insurance.app.application.port.input;

import com.insurance.app.application.dto.request.ProcessPaymentRequest;
import com.insurance.app.application.dto.response.PaymentResponse;

import java.util.List;

public interface PaymentInputPort {
    PaymentResponse createPayment(ProcessPaymentRequest request, Long creatorUserId);
    PaymentResponse approvePayment(Long paymentId, Long managerId);
    PaymentResponse rejectPayment(Long paymentId, Long managerId);
    PaymentResponse getPaymentById(Long paymentId);
    List<PaymentResponse> getPendingPayments();
    void processExpiredPayments();
}
