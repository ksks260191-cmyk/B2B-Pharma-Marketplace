package com.pharma.marketplace.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String description;
    
    @Column(nullable = false, unique = true)
    private String sku;
    
    @Column(nullable = false)
    private BigDecimal price;
    
    @Column(nullable = false)
    private Integer stockCount;
    
    private String manufacturer;
    
    private String category;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wholesaler_id")
    private Wholesaler wholesaler;
    
    public Product(String name, String description, String sku, BigDecimal price, 
                   Integer stockCount, String manufacturer, String category, Wholesaler wholesaler) {
        this.name = name;
        this.description = description;
        this.sku = sku;
        this.price = price;
        this.stockCount = stockCount;
        this.manufacturer = manufacturer;
        this.category = category;
        this.wholesaler = wholesaler;
    }
    
    public void updateStock(int quantity) {
        this.stockCount += quantity;
    }
}
