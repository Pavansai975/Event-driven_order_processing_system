package com.pavan.ordersystem.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CreateOrderRequest(
        @NotBlank String productId,
        @Min(1) int quantity,
        @Positive double amount
) {}
