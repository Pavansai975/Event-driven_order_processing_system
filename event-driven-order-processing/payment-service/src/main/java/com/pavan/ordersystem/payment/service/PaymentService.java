package com.pavan.ordersystem.payment.service;

import com.pavan.ordersystem.payment.event.OrderCreatedEvent;
import com.pavan.ordersystem.payment.event.PaymentCompletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final KafkaTemplate<String, PaymentCompletedEvent> kafkaTemplate;
    private final String paymentCompletedTopic;

    public PaymentService(
            KafkaTemplate<String, PaymentCompletedEvent> kafkaTemplate,
            @Value("${app.topics.payment-completed}") String paymentCompletedTopic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.paymentCompletedTopic = paymentCompletedTopic;
    }

    @Retryable(maxAttempts = 3, backoff = @Backoff(delay = 1000))
    public void processPayment(OrderCreatedEvent orderEvent) {
        log.info("Processing payment. orderId={}, amount={}",
                orderEvent.orderId(), orderEvent.amount());

        PaymentCompletedEvent paymentEvent = new PaymentCompletedEvent(
                orderEvent.orderId(),
                orderEvent.productId(),
                orderEvent.quantity(),
                orderEvent.amount(),
                "PAYMENT_SUCCESS"
        );

        kafkaTemplate.send(paymentCompletedTopic, orderEvent.orderId(), paymentEvent);

        log.info("Published payment-completed event. orderId={}", orderEvent.orderId());
    }
}
