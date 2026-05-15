package com.pavan.ordersystem.inventory.event;

public record InventoryUpdatedEvent(
        String orderId,
        String productId,
        int quantity,
        String inventoryStatus
) {}
