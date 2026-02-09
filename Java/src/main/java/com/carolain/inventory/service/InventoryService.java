package com.carolain.inventory.service;

import com.carolain.inventory.model.Product;
import com.carolain.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final NotificationService notificationService;

    @Transactional
    public void processSale(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.reduceStock(quantity);
        productRepository.save(product);

        if (product.isLowStock()) {
            notificationService.sendAlert(
                    "ALERT: Low stock for " + product.getName() + " by " + product.getManufacturer()
            );
        }
    }
}