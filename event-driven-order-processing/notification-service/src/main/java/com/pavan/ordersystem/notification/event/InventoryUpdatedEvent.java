package com.pavan.ordersystem.notification.event;

public record InventoryUpdatedEvent(
        String orderId,
        String productId,
        int quantity,
        String inventoryStatus
) {}
