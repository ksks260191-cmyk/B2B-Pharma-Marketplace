package com.pharma.marketplace.controller;

import com.pharma.marketplace.model.Product;
import com.pharma.marketplace.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Product>> getAvailableProducts() {
        return ResponseEntity.ok(productService.getAvailableProducts());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }
    
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductRequest request) {
        try {
            Product product = productService.createProduct(
                request.getName(),
                request.getDescription(),
                request.getSku(),
                request.getPrice(),
                request.getStockCount(),
                request.getManufacturer(),
                request.getCategory(),
                request.getWholesalerId()
            );
            return ResponseEntity.ok(product);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            if (e.getMessage().contains("SKU")) {
                return ResponseEntity.badRequest()
                    .body(Map.of("error", "A product with SKU '" + request.getSku() + "' already exists. Please use a unique SKU."));
            }
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Failed to create product. Please check all fields."));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @PutMapping("/{id}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long id, 
                                               @RequestBody Map<String, Integer> request) {
        Integer quantity = request.get("quantity");
        Product product = productService.updateStock(id, quantity);
        return ResponseEntity.ok(product);
    }
    
    public static class ProductRequest {
        private String name;
        private String description;
        private String sku;
        private java.math.BigDecimal price;
        private Integer stockCount;
        private String manufacturer;
        private String category;
        private Long wholesalerId;
        
        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }
        public java.math.BigDecimal getPrice() { return price; }
        public void setPrice(java.math.BigDecimal price) { this.price = price; }
        public Integer getStockCount() { return stockCount; }
        public void setStockCount(Integer stockCount) { this.stockCount = stockCount; }
        public String getManufacturer() { return manufacturer; }
        public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public Long getWholesalerId() { return wholesalerId; }
        public void setWholesalerId(Long wholesalerId) { this.wholesalerId = wholesalerId; }
    }
}
