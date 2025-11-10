package com.pharma.marketplace.service;

import com.pharma.marketplace.model.*;
import com.pharma.marketplace.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final RetailerRepository retailerRepository;
    private final WholesalerRepository wholesalerRepository;
    private final ProductRepository productRepository;
    private final ProductService productService;
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }
    
    public List<Order> getOrdersByRetailerId(Long retailerId) {
        return orderRepository.findByRetailerId(retailerId);
    }
    
    public List<Order> getOrdersByRetailer(Long retailerId) {
        return orderRepository.findByRetailerId(retailerId);
    }
    
    public List<Order> getOrdersByWholesaler(Long wholesalerId) {
        return orderRepository.findByWholesalerId(wholesalerId);
    }
    
    @Transactional
    public Order createOrder(Long retailerId, Long wholesalerId, List<OrderItemRequest> items) {
        Retailer retailer = retailerRepository.findById(retailerId)
            .orElseThrow(() -> new RuntimeException("Retailer not found"));
        
        Wholesaler wholesaler = wholesalerRepository.findById(wholesalerId)
            .orElseThrow(() -> new RuntimeException("Wholesaler not found"));
        
        Order order = new Order();
        order.setOrderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setRetailer(retailer);
        order.setWholesaler(wholesaler);
        order.setStatus(Order.OrderStatus.PENDING);
        order.setOrderDate(LocalDateTime.now());
        
        for (OrderItemRequest itemRequest : items) {
            Product product = productRepository.findById(itemRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
            
            if (product.getStockCount() < itemRequest.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }
            
            OrderItem orderItem = new OrderItem(product, itemRequest.getQuantity(), product.getPrice());
            orderItem.calculateSubtotal();
            order.addOrderItem(orderItem);
        }
        
        order.calculateTotalAmount();
        return orderRepository.save(order);
    }
    
    @Transactional
    public Order updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        
        if (status == Order.OrderStatus.CONFIRMED) {
            // Decrease stock when order is confirmed
            for (OrderItem item : order.getOrderItems()) {
                productService.decreaseStock(item.getProduct().getId(), item.getQuantity());
            }
        }
        
        if (status == Order.OrderStatus.DELIVERED) {
            order.setDeliveryDate(LocalDateTime.now());
        }
        
        return orderRepository.save(order);
    }
    
    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;
        
        public OrderItemRequest() {}
        
        public OrderItemRequest(Long productId, Integer quantity) {
            this.productId = productId;
            this.quantity = quantity;
        }
        
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }
}
