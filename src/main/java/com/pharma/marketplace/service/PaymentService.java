package com.pharma.marketplace.service;

import com.pharma.marketplace.model.Order;
import com.pharma.marketplace.model.Payment;
import com.pharma.marketplace.repository.OrderRepository;
import com.pharma.marketplace.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final OrderService orderService;
    
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }
    
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
    }
    
    public Payment getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId)
            .orElseThrow(() -> new RuntimeException("Payment not found for order: " + orderId));
    }
    
    @Transactional
    public Payment processPayment(Long orderId, Payment.PaymentMethod paymentMethod) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (order.getStatus() != Order.OrderStatus.CONFIRMED) {
            throw new RuntimeException("Order must be confirmed before payment");
        }
        
        // Check if payment already exists
        if (paymentRepository.findByOrderId(orderId).isPresent()) {
            throw new RuntimeException("Payment already exists for this order");
        }
        
        String transactionId = "TXN-" + UUID.randomUUID().toString().toUpperCase();
        Payment payment = new Payment(order, order.getTotalAmount(), paymentMethod, transactionId);
        payment.setStatus(Payment.PaymentStatus.PROCESSING);
        
        // Simulate payment processing
        boolean paymentSuccess = simulatePaymentGateway(payment);
        
        if (paymentSuccess) {
            payment.setStatus(Payment.PaymentStatus.COMPLETED);
            payment.setPaymentGatewayResponse("Payment processed successfully");
            payment.setPaymentDate(LocalDateTime.now());
            
            // Update order status to PAID
            orderService.updateOrderStatus(orderId, Order.OrderStatus.PAID);
        } else {
            payment.setStatus(Payment.PaymentStatus.FAILED);
            payment.setPaymentGatewayResponse("Payment processing failed");
        }
        
        return paymentRepository.save(payment);
    }
    
    @Transactional
    public Payment updatePaymentStatus(Long paymentId, Payment.PaymentStatus status) {
        Payment payment = getPaymentById(paymentId);
        payment.setStatus(status);
        return paymentRepository.save(payment);
    }
    
    private boolean simulatePaymentGateway(Payment payment) {
        // Simulate payment gateway processing - always returns true for demo
        try {
            Thread.sleep(100); // Simulate processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}
