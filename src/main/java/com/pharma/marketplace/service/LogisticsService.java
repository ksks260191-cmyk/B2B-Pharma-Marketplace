package com.pharma.marketplace.service;

import com.pharma.marketplace.model.Logistics;
import com.pharma.marketplace.model.Order;
import com.pharma.marketplace.repository.LogisticsRepository;
import com.pharma.marketplace.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LogisticsService {
    
    private final LogisticsRepository logisticsRepository;
    private final OrderRepository orderRepository;
    private final OrderService orderService;
    
    public List<Logistics> getAllLogistics() {
        return logisticsRepository.findAll();
    }
    
    public Logistics getLogisticsById(Long id) {
        return logisticsRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Logistics not found with id: " + id));
    }
    
    public Logistics getLogisticsByOrderId(Long orderId) {
        return logisticsRepository.findByOrderId(orderId)
            .orElseThrow(() -> new RuntimeException("Logistics not found for order: " + orderId));
    }
    
    public Logistics trackShipment(String trackingNumber) {
        return logisticsRepository.findByTrackingNumber(trackingNumber)
            .orElseThrow(() -> new RuntimeException("Shipment not found with tracking: " + trackingNumber));
    }
    
    @Transactional
    public Logistics createLogistics(Long orderId, String carrier, String vehicleNumber, 
                                     String driverName, String driverPhone) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (order.getStatus() != Order.OrderStatus.PAID) {
            throw new RuntimeException("Order must be paid before creating logistics");
        }
        
        // Check if logistics already exists
        if (logisticsRepository.findByOrderId(orderId).isPresent()) {
            throw new RuntimeException("Logistics already exists for this order");
        }
        
        String trackingNumber = "TRK-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
        LocalDateTime estimatedDelivery = LocalDateTime.now().plusDays(3);
        
        Logistics logistics = new Logistics(order, trackingNumber, carrier, estimatedDelivery);
        logistics.setVehicleNumber(vehicleNumber);
        logistics.setDriverName(driverName);
        logistics.setDriverPhone(driverPhone);
        logistics.setPickupAddress(order.getWholesaler().getAddress());
        logistics.setDeliveryAddress(order.getRetailer().getAddress());
        logistics.setStatus(Logistics.LogisticsStatus.PENDING);
        
        return logisticsRepository.save(logistics);
    }
    
    @Transactional
    public Logistics updateLogisticsStatus(Long logisticsId, Logistics.LogisticsStatus status, 
                                          String currentLocation) {
        Logistics logistics = getLogisticsById(logisticsId);
        logistics.setStatus(status);
        
        if (currentLocation != null && !currentLocation.isEmpty()) {
            logistics.setCurrentLocation(currentLocation);
        }
        
        if (status == Logistics.LogisticsStatus.PICKED_UP) {
            logistics.setDispatchDate(LocalDateTime.now());
            orderService.updateOrderStatus(logistics.getOrder().getId(), Order.OrderStatus.SHIPPED);
        }
        
        if (status == Logistics.LogisticsStatus.DELIVERED) {
            logistics.setActualDeliveryDate(LocalDateTime.now());
            orderService.updateOrderStatus(logistics.getOrder().getId(), Order.OrderStatus.DELIVERED);
        }
        
        return logisticsRepository.save(logistics);
    }
}
