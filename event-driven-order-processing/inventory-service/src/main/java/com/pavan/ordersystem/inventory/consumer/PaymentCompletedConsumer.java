package com.pavan.ordersystem.inventory.consumer;

import com.pavan.ordersystem.inventory.event.PaymentCompletedEvent;
import com.pavan.ordersystem.inventory.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentCompletedConsumer {

    private static final Logger log = LoggerFactory.getLogger(PaymentCompletedConsumer.class);

    private final InventoryService inventoryService;

    public PaymentCompletedConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "${app.topics.payment-completed}", groupId = "inventory-service-group")
    public void consume(PaymentCompletedEvent event) {
        log.info("Consumed payment-completed event. orderId={}", event.orderId());
        inventoryService.updateInventory(event);
    }
}
