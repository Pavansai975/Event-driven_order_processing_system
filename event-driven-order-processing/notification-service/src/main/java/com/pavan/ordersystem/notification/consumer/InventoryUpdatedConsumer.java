package com.pavan.ordersystem.notification.consumer;

import com.pavan.ordersystem.notification.event.InventoryUpdatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryUpdatedConsumer {

    private static final Logger log = LoggerFactory.getLogger(InventoryUpdatedConsumer.class);

    @KafkaListener(topics = "${app.topics.inventory-updated}", groupId = "notification-service-group")
    public void consume(InventoryUpdatedEvent event) {
        log.info("Notification sent. orderId={}, productId={}, status={}",
                event.orderId(), event.productId(), event.inventoryStatus());
    }
}
