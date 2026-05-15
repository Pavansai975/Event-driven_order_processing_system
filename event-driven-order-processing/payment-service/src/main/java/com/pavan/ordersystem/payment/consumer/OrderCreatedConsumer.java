package com.pavan.ordersystem.payment.consumer;

import com.pavan.ordersystem.payment.event.OrderCreatedEvent;
import com.pavan.ordersystem.payment.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedConsumer {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedConsumer.class);

    private final PaymentService paymentService;

    public OrderCreatedConsumer(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @KafkaListener(topics = "${app.topics.order-created}", groupId = "payment-service-group")
    public void consume(OrderCreatedEvent event) {
        log.info("Consumed order-created event. orderId={}", event.orderId());
        paymentService.processPayment(event);
    }
}
