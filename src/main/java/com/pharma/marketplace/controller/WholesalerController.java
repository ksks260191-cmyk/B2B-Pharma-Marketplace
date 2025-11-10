package com.pharma.marketplace.controller;

import com.pharma.marketplace.model.Wholesaler;
import com.pharma.marketplace.repository.WholesalerRepository;
import com.pharma.marketplace.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wholesalers")
@RequiredArgsConstructor
public class WholesalerController {
    
    private final WholesalerRepository wholesalerRepository;
    private final ProductService productService;
    
    @GetMapping
    public ResponseEntity<List<Wholesaler>> getAllWholesalers() {
        return ResponseEntity.ok(wholesalerRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Wholesaler> getWholesalerById(@PathVariable Long id) {
        return wholesalerRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/stock")
    public ResponseEntity<?> getWholesalerStock(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductsByWholesaler(id));
    }
    
    @PostMapping
    public ResponseEntity<Wholesaler> createWholesaler(@RequestBody Wholesaler wholesaler) {
        return ResponseEntity.ok(wholesalerRepository.save(wholesaler));
    }
}
