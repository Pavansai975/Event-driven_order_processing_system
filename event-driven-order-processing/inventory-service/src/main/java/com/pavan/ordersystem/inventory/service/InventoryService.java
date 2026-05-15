package com.pavan.ordersystem.inventory.service;

import com.pavan.ordersystem.inventory.event.InventoryUpdatedEvent;
import com.pavan.ordersystem.inventory.event.PaymentCompletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private static final Logger log = LoggerFactory.getLogger(InventoryService.class);

    private final KafkaTemplate<String, InventoryUpdatedEvent> kafkaTemplate;
    private final String inventoryUpdatedTopic;

    public InventoryService(
            KafkaTemplate<String, InventoryUpdatedEvent> kafkaTemplate,
            @Value("${app.topics.inventory-updated}") String inventoryUpdatedTopic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.inventoryUpdatedTopic = inventoryUpdatedTopic;
    }

    @Retryable(maxAttempts = 3, backoff = @Backoff(delay = 1000))
    public void updateInventory(PaymentCompletedEvent paymentEvent) {
        log.info("Updating inventory. orderId={}, productId={}, quantity={}",
                paymentEvent.orderId(), paymentEvent.productId(), paymentEvent.quantity());

        InventoryUpdatedEvent inventoryEvent = new InventoryUpdatedEvent(
                paymentEvent.orderId(),
                paymentEvent.productId(),
                paymentEvent.quantity(),
                "INVENTORY_UPDATED"
        );

        kafkaTemplate.send(inventoryUpdatedTopic, paymentEvent.orderId(), inventoryEvent);

        log.info("Published inventory-updated event. orderId={}", paymentEvent.orderId());
    }
}
