package com.payflow.payment_service.service.serviceImpl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.payflow.payment_service.client.MerchantFeignClient;
import com.payflow.payment_service.dto.request.CreatePaymentRequest;
import com.payflow.payment_service.dto.request.UpdateStatusRequest;
import com.payflow.payment_service.dto.response.CreatePaymentResponse;
import com.payflow.payment_service.dto.response.MerchantValidationResponse;
import com.payflow.payment_service.dto.response.PaymentResponse;
import com.payflow.payment_service.entity.Payment;
import com.payflow.payment_service.enums.PaymentStatus;
import com.payflow.payment_service.event.PaymentCreatedEvent;
import com.payflow.payment_service.exception.InvalidMerchantException;
import com.payflow.payment_service.exception.PaymentAlreadyExistsException;
import com.payflow.payment_service.exception.PaymentNotFoundException;
import com.payflow.payment_service.repository.PaymentRepository;
import com.payflow.payment_service.service.interfaces.PaymentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;

    private final MerchantFeignClient merchantFeignClient;

    private final KafkaProducerService kafkaProducerService;
    
    @Override
    public CreatePaymentResponse createPayment(String apiKey,String idempotencyKey,CreatePaymentRequest request) {

        MerchantValidationResponse merchant =
                merchantFeignClient.validateMerchant(apiKey);

        if (!merchant.isActive()) {
            throw new InvalidMerchantException(
                    "Merchant is inactive.");
        }

        if (repository.existsByOrderId(request.getOrderId())) {
            throw new PaymentAlreadyExistsException(
                    "Order already exists.");
        }

        repository.findByIdempotencyKey(idempotencyKey)
                .ifPresent(payment -> {
                    throw new PaymentAlreadyExistsException(
                            "Duplicate request.");
                });

        Payment payment = Payment.builder()
                .paymentId(UUID.randomUUID().toString())
                .merchantId(merchant.getMerchantId())
                .orderId(request.getOrderId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .paymentMethod(request.getPaymentMethod())
                .status(PaymentStatus.PENDING)
                .idempotencyKey(idempotencyKey)
                .description(request.getDescription())
                .build();

        repository.save(payment);

        PaymentCreatedEvent event =
                PaymentCreatedEvent.builder()
                        .paymentId(payment.getPaymentId())
                        .merchantId(payment.getMerchantId())
                        .orderId(payment.getOrderId())
                        .amount(payment.getAmount())
                        .currency(payment.getCurrency())
                        .paymentMethod(payment.getPaymentMethod())
                        .status(payment.getStatus())
                        .build();

        kafkaProducerService.publish(event);
        
        
        log.info("Payment Created : {}", payment.getPaymentId());

        return CreatePaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .orderId(payment.getOrderId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .message("Payment Created Successfully")
                .build();
    }

    private PaymentResponse map(Payment payment){

        return PaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .merchantId(payment.getMerchantId())
                .orderId(payment.getOrderId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .paymentMethod(payment.getPaymentMethod())
                .status(payment.getStatus())
                .description(payment.getDescription())
                .build();

    }
    
    @Override
    public PaymentResponse getPayment(String paymentId){

        Payment payment = repository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found"));

        return map(payment);

    }
    
    
    @Override
    public PaymentResponse getByOrderId(String orderId){

        Payment payment = repository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found"));

        return map(payment);

    }
    
    
    @Override
    public PaymentResponse updateStatus(
            String paymentId,
            UpdateStatusRequest request){

        Payment payment = repository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found"));

        payment.setStatus(request.getStatus());

        repository.save(payment);
        
        PaymentCreatedEvent event =
                PaymentCreatedEvent.builder()
                        .paymentId(payment.getPaymentId())
                        .merchantId(payment.getMerchantId())
                        .orderId(payment.getOrderId())
                        .amount(payment.getAmount())
                        .currency(payment.getCurrency())
                        .paymentMethod(payment.getPaymentMethod())
                        .status(payment.getStatus())
                        .build();

        kafkaProducerService.publish(event);

        return map(payment);

    }

    @Override
    public PaymentResponse refund(String paymentId){

        Payment payment = repository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException("Payment not found"));

        if(payment.getStatus()!=PaymentStatus.SUCCESS){

            throw new IllegalStateException(
                    "Only successful payments can be refunded");

        }

        payment.setStatus(PaymentStatus.REFUNDED);

        repository.save(payment);
        
        PaymentCreatedEvent event =
                PaymentCreatedEvent.builder()
                        .paymentId(payment.getPaymentId())
                        .merchantId(payment.getMerchantId())
                        .orderId(payment.getOrderId())
                        .amount(payment.getAmount())
                        .currency(payment.getCurrency())
                        .paymentMethod(payment.getPaymentMethod())
                        .status(payment.getStatus())
                        .build();

        kafkaProducerService.publish(event);

        return map(payment);

    }
    
    
}