package com.carolain.inventory.cucumber;

import com.carolain.inventory.model.Product;
import com.carolain.inventory.repository.ProductRepository;
import com.carolain.inventory.service.InventoryService;
import com.carolain.inventory.service.NotificationService;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class StepDefinitions {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private NotificationService notificationService;

    private Long currentProductId;

    private Exception capturedException;

    @Given("the product {string} by {string} has {int} units in stock")
    public void setupProduct(String name, String manufacturer, int initialStock) {
        productRepository.deleteAll();
        this.capturedException = null; // Clean previous errors

        Product product = new Product();
        product.setName(name);
        product.setManufacturer(manufacturer);
        product.setStock(initialStock);

        Product savedProduct = productRepository.save(product);
        this.currentProductId = savedProduct.getId();
    }

    @When("a sale of {int} units is made")
    public void makeSale(int quantity) {
        inventoryService.processSale(currentProductId, quantity);
    }

    @Then("the current stock should be {int}")
    public void verifyStock(int expectedStock) {
        Product product = productRepository.findById(currentProductId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        assertEquals(expectedStock, product.getStock());
    }

    @And("a low stock alert should be sent")
    public void verifyAlert() {
        verify(notificationService, times(1)).sendAlert(anyString());
    }

    @When("a sale of {int} units is attempted")
    public void attemptSale(int quantity) {
        try {
            inventoryService.processSale(currentProductId, quantity);
        } catch (Exception e) {
            this.capturedException = e;
        }
    }

    @Then("the sale should be rejected with an error")
    public void verifyError() {
        // Verify the error has occurred
        assertNotNull(capturedException, "an error was expected :(");

        // Verify the message is correct
        // Note: The message should be the same as the defined in Product.java
        assertTrue(capturedException.getMessage().contains("Insufficient stock for product {string}"));
    }

    @Then("the stock should remain {int}")
    public void verifyStockUnchanged(int originalStock) {
        // The stock shouldn't change because the sale failed
        Product product = productRepository.findById(currentProductId).orElseThrow();
        assertEquals(originalStock, product.getStock());
    }
}