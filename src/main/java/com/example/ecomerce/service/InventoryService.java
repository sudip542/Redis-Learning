package com.example.ecomerce.service;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final RedisLockService lockService;

    public InventoryService(RedisLockService lockService) {
        this.lockService = lockService;
    }

    public String purchaseProduct(Long productId) {

        String lockValue = lockService.acquireLock(productId);

        if (lockValue == null) {
            return "Product is currently being processed. Try again.";
        }

        try {

            System.out.println("Lock acquired for product: " + productId);

            // Simulate inventory processing
            Thread.sleep(3000);

            return "Product reservation processed successfully";

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "Inventory processing interrupted", e
            );

        } finally {

            boolean released =
                    lockService.releaseLock(productId, lockValue);

            System.out.println("Lock released: " + released);
        }
    }
}