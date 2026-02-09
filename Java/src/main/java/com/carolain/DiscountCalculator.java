package com.carolain;

public class DiscountCalculator {

    public double calculateDiscount(double totalAmount) {
        if (totalAmount < 0) {
            throw new IllegalArgumentException("The discount amount cannot be negative");
        }

        if (totalAmount > 1000) {
            return totalAmount * 0.10; // 10% discount
        }

        return 0;
    }
}