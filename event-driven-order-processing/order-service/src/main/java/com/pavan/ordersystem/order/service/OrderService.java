package com.pavan.ordersystem.order.service;

import com.pavan.ordersystem.order.dto.CreateOrderRequest;
import com.pavan.ordersystem.order.dto.OrderResponse;
import com.pavan.ordersystem.order.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private final String orderCreatedTopic;

    public OrderService(
            KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate,
            @Value("${app.topics.order-created}") String orderCreatedTopic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.orderCreatedTopic = orderCreatedTopic;
    }

    public OrderResponse createOrder(CreateOrderRequest request) {
        String orderId = "ORD-" + UUID.randomUUID();

        OrderCreatedEvent event = new OrderCreatedEvent(
                orderId,
                request.productId(),
                request.quantity(),
                request.amount(),
                "ORDER_CREATED"
        );

        log.info("Publishing order-created event. orderId={}, productId={}, quantity={}",
                orderId, request.productId(), request.quantity());

        kafkaTemplate.send(orderCreatedTopic, orderId, event);

        return new OrderResponse(
                orderId,
                request.productId(),
                request.quantity(),
                request.amount(),
                "ORDER_CREATED"
        );
    }
}
