package com.pharma.marketplace.repository;

import com.pharma.marketplace.model.Product;
import com.pharma.marketplace.model.Wholesaler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);
    List<Product> findByWholesaler(Wholesaler wholesaler);
    List<Product> findByWholesalerId(Long wholesalerId);
    List<Product> findByCategory(String category);
    List<Product> findByStockCountGreaterThan(Integer count);
}
