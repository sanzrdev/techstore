package com.sanz.techstore.dto;

/**
 * Dto compartido para microservicion Inventory-service
 * @param productId
 * @param stock
 */
public record InventoryResponse(
        Long productId,
        Integer stock
) {
}
