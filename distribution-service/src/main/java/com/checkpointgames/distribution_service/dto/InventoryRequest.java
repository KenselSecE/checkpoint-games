package com.checkpointgames.distribution_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record InventoryRequest(
        @NotNull(message = "productId is required") Long productId,
        @NotNull(message = "centreId is required") Long centreId,
        @NotNull(message = "quantity is required")
        @Min(value = 0, message = "quantity cannot be negative") Integer quantity) {
}