package com.pharma.marketplace.controller;

import com.pharma.marketplace.model.Retailer;
import com.pharma.marketplace.repository.RetailerRepository;
import com.pharma.marketplace.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/retailers")
@RequiredArgsConstructor
public class RetailerController {
    
    private final RetailerRepository retailerRepository;
    private final OrderService orderService;
    
    @GetMapping
    public ResponseEntity<List<Retailer>> getAllRetailers() {
        return ResponseEntity.ok(retailerRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Retailer> getRetailerById(@PathVariable Long id) {
        return retailerRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/orders")
    public ResponseEntity<?> getRetailerOrders(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrdersByRetailer(id));
    }
    
    @PostMapping
    public ResponseEntity<Retailer> createRetailer(@RequestBody Retailer retailer) {
        return ResponseEntity.ok(retailerRepository.save(retailer));
    }
}
