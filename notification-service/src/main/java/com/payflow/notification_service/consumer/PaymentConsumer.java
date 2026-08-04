package com.payflow.notification_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.payflow.payment_service.event.PaymentCreatedEvent;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class PaymentConsumer {

    @KafkaListener(
            topics = "payment-created",
            groupId = "notification-group")
    public void consume(PaymentCreatedEvent event) {

        log.info("Payment Received {}", event.getPaymentId());

        log.info("Sending Email...");

        log.info("Sending SMS...");

    }

}