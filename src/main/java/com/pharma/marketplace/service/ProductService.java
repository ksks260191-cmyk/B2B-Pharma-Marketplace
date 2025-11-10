package com.pharma.marketplace.service;

import com.pharma.marketplace.model.Product;
import com.pharma.marketplace.model.Wholesaler;
import com.pharma.marketplace.repository.ProductRepository;
import com.pharma.marketplace.repository.WholesalerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;
    private final WholesalerRepository wholesalerRepository;
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public Product getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }
    
    public List<Product> getProductsByWholesaler(Long wholesalerId) {
        return productRepository.findByWholesalerId(wholesalerId);
    }
    
    public List<Product> getAvailableProducts() {
        return productRepository.findByStockCountGreaterThan(0);
    }
    
    @Transactional
    public Product createProduct(String name, String description, String sku, 
                                 BigDecimal price, Integer stockCount, 
                                 String manufacturer, String category, Long wholesalerId) {
        Wholesaler wholesaler = wholesalerRepository.findById(wholesalerId)
            .orElseThrow(() -> new RuntimeException("Wholesaler not found"));
        
        Product product = new Product(name, description, sku, price, stockCount, 
                                     manufacturer, category, wholesaler);
        return productRepository.save(product);
    }
    
    @Transactional
    public Product updateStock(Long productId, Integer quantity) {
        Product product = getProductById(productId);
        product.updateStock(quantity);
        return productRepository.save(product);
    }
    
    @Transactional
    public void decreaseStock(Long productId, Integer quantity) {
        Product product = getProductById(productId);
        if (product.getStockCount() < quantity) {
            throw new RuntimeException("Insufficient stock for product: " + product.getName());
        }
        product.updateStock(-quantity);
        productRepository.save(product);
    }
}
