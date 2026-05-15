package com.pavan.ordersystem.order.event;

public record OrderCreatedEvent(
        String orderId,
        String productId,
        int quantity,
        double amount,
        String status
) {}
