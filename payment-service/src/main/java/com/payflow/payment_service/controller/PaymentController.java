package com.payflow.payment_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.payflow.payment_service.dto.request.CreatePaymentRequest;
import com.payflow.payment_service.dto.request.UpdateStatusRequest;
import com.payflow.payment_service.dto.response.CreatePaymentResponse;
import com.payflow.payment_service.dto.response.PaymentResponse;
import com.payflow.payment_service.service.interfaces.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatePaymentResponse create(

            @RequestHeader("X-API-Key")
            String apiKey,

            @RequestHeader("Idempotency-Key")
            String idempotencyKey,

            @Valid
            @RequestBody
            CreatePaymentRequest request) {

        return paymentService.createPayment(apiKey, idempotencyKey, request);

    }

    
    @GetMapping("/{paymentId}")
    public PaymentResponse getPayment(@PathVariable String paymentId){

        return paymentService.getPayment(paymentId);

    }
    
    @GetMapping("/order/{orderId}")
    public PaymentResponse getByOrder(@PathVariable String orderId){

        return paymentService.getByOrderId(orderId);

    }
    
    
    @PatchMapping("/{paymentId}/status")
    public PaymentResponse updateStatus(@PathVariable String paymentId,  @RequestBody UpdateStatusRequest request){

        return paymentService.updateStatus(paymentId, request);

    }
    
    @PostMapping("/{paymentId}/refund")
    public PaymentResponse refund(@PathVariable String paymentId){

        return paymentService.refund(paymentId);

    }
    
    
    
}