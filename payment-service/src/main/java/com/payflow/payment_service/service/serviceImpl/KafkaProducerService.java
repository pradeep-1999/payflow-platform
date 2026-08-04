package com.payflow.payment_service.service.serviceImpl;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.payflow.payment_service.event.PaymentCreatedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "payment-created";

    public void publish(PaymentCreatedEvent event) {

        kafkaTemplate.send(TOPIC, event.getPaymentId(), event);

        log.info("Published PaymentCreatedEvent {}", event.getPaymentId());

    }

}