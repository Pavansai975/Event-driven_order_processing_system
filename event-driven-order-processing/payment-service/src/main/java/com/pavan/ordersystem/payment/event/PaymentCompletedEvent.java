package com.pavan.ordersystem.payment.event;

public record PaymentCompletedEvent(
        String orderId,
        String productId,
        int quantity,
        double amount,
        String paymentStatus
) {}
