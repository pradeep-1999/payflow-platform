package com.payflow.payment_service.service.interfaces;

import com.payflow.payment_service.dto.request.CreatePaymentRequest;
import com.payflow.payment_service.dto.request.UpdateStatusRequest;
import com.payflow.payment_service.dto.response.CreatePaymentResponse;
import com.payflow.payment_service.dto.response.PaymentResponse;

public interface PaymentService {

    CreatePaymentResponse createPayment(
            String apiKey,
            String idempotencyKey,
            CreatePaymentRequest request);

    PaymentResponse getPayment(String paymentId);

    PaymentResponse getByOrderId(String orderId);

    PaymentResponse updateStatus(
            String paymentId,
            UpdateStatusRequest request);

    PaymentResponse refund(String paymentId);

}