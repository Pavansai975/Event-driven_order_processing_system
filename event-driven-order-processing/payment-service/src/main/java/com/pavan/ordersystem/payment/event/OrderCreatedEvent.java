package com.pavan.ordersystem.payment.event;

public record OrderCreatedEvent(
        String orderId,
        String productId,
        int quantity,
        double amount,
        String status
) {}
