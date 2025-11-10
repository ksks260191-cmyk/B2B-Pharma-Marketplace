package com.pharma.marketplace.controller;

import com.pharma.marketplace.model.Order;
import com.pharma.marketplace.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }
    
    @GetMapping("/retailer/{retailerId}")
    public ResponseEntity<List<Order>> getOrdersByRetailer(@PathVariable Long retailerId) {
        return ResponseEntity.ok(orderService.getOrdersByRetailerId(retailerId));
    }
    
    @GetMapping("/wholesaler/{wholesalerId}")
    public ResponseEntity<List<Order>> getOrdersByWholesaler(@PathVariable Long wholesalerId) {
        return ResponseEntity.ok(orderService.getOrdersByWholesaler(wholesalerId));
    }
    
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request) {
        Order order = orderService.createOrder(
            request.getRetailerId(),
            request.getWholesalerId(),
            request.getItems()
        );
        return ResponseEntity.ok(order);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, 
                                                   @RequestBody StatusRequest request) {
        Order order = orderService.updateOrderStatus(id, request.getStatus());
        return ResponseEntity.ok(order);
    }
    
    public static class OrderRequest {
        private Long retailerId;
        private Long wholesalerId;
        private List<OrderService.OrderItemRequest> items;
        
        public Long getRetailerId() { return retailerId; }
        public void setRetailerId(Long retailerId) { this.retailerId = retailerId; }
        public Long getWholesalerId() { return wholesalerId; }
        public void setWholesalerId(Long wholesalerId) { this.wholesalerId = wholesalerId; }
        public List<OrderService.OrderItemRequest> getItems() { return items; }
        public void setItems(List<OrderService.OrderItemRequest> items) { this.items = items; }
    }
    
    public static class StatusRequest {
        private Order.OrderStatus status;
        
        public Order.OrderStatus getStatus() { return status; }
        public void setStatus(Order.OrderStatus status) { this.status = status; }
    }
}
