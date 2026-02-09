package com.carolain.inventory.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void shouldThrowException_whenStockIsInsufficient() {
        Product product = new Product(1L, "Mouse", "Logitech", 5);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            product.reduceStock(10);
        });

        assertEquals("Insufficient stock for product: Mouse", exception.getMessage());
    }
}