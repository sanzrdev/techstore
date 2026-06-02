package com.sanz.inventory_service.dto;

public record InventoryResponse(
        Long productId,
        Integer stock
) {
}
