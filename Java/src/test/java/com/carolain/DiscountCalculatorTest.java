package com.carolain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class DiscountCalculatorTest {

    DiscountCalculator calculator = new DiscountCalculator();

    @Test
    @DisplayName("Should apply the 10% of discount is the amount is more than 1000")
    void testUpperDiscountaplicar() {
        double result = calculator.calculateDiscount(1500.0);
        assertEquals(150.0, result, "El descuento debería ser de 150");
    }

    @Test
    @DisplayName("Shouldn't apply the discount if the amount is less or equal than 1000")
    void testNoDiscount() {
        double result = calculator.calculateDiscount(500.0);
        assertEquals(0, result, "Discount should be 0");
    }

    @Test
    @DisplayName("Should throw an exception for the negative values")
    void testNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateDiscount(-100);
        });
    }
}