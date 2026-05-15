package com.pavan.ordersystem.order.dto;

public record OrderResponse(
        String orderId,
        String productId,
        int quantity,
        double amount,
        String status
) {}
