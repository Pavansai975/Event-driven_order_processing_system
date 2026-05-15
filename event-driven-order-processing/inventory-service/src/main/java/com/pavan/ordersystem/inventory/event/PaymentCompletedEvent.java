package com.pavan.ordersystem.inventory.event;

public record PaymentCompletedEvent(
        String orderId,
        String productId,
        int quantity,
        double amount,
        String paymentStatus
) {}
