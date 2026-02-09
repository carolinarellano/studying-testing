package com.carolain.inventory.controller;

import com.carolain.inventory.controller.dto.SaleRequest;
import com.carolain.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/sale")
    public ResponseEntity<String> registerSale(@RequestBody SaleRequest request) {
        inventoryService.processSale(request.productId(), request.quantity());
        return ResponseEntity.ok("Sale registered successfully");
    }
}