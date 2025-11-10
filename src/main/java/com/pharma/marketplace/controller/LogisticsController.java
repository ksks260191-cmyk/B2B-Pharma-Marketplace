package com.pharma.marketplace.controller;

import com.pharma.marketplace.model.Logistics;
import com.pharma.marketplace.service.LogisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/logistics")
@RequiredArgsConstructor
public class LogisticsController {
    
    private final LogisticsService logisticsService;
    
    @GetMapping
    public ResponseEntity<List<Logistics>> getAllLogistics() {
        return ResponseEntity.ok(logisticsService.getAllLogistics());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Logistics> getLogisticsById(@PathVariable Long id) {
        return ResponseEntity.ok(logisticsService.getLogisticsById(id));
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Logistics> getLogisticsByOrderId(@PathVariable Long orderId) {
        return ResponseEntity.ok(logisticsService.getLogisticsByOrderId(orderId));
    }
    
    @GetMapping("/track/{trackingNumber}")
    public ResponseEntity<Logistics> trackShipment(@PathVariable String trackingNumber) {
        return ResponseEntity.ok(logisticsService.trackShipment(trackingNumber));
    }
    
    @PostMapping
    public ResponseEntity<Logistics> createLogistics(@RequestBody LogisticsRequest request) {
        Logistics logistics = logisticsService.createLogistics(
            request.getOrderId(),
            request.getCarrier(),
            request.getVehicleNumber(),
            request.getDriverName(),
            request.getDriverPhone()
        );
        return ResponseEntity.ok(logistics);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Logistics> updateLogisticsStatus(@PathVariable Long id, 
                                                           @RequestBody StatusRequest request) {
        Logistics logistics = logisticsService.updateLogisticsStatus(
            id, 
            request.getStatus(), 
            request.getCurrentLocation()
        );
        return ResponseEntity.ok(logistics);
    }
    
    public static class LogisticsRequest {
        private Long orderId;
        private String carrier;
        private String vehicleNumber;
        private String driverName;
        private String driverPhone;
        
        public Long getOrderId() { return orderId; }
        public void setOrderId(Long orderId) { this.orderId = orderId; }
        public String getCarrier() { return carrier; }
        public void setCarrier(String carrier) { this.carrier = carrier; }
        public String getVehicleNumber() { return vehicleNumber; }
        public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
        public String getDriverName() { return driverName; }
        public void setDriverName(String driverName) { this.driverName = driverName; }
        public String getDriverPhone() { return driverPhone; }
        public void setDriverPhone(String driverPhone) { this.driverPhone = driverPhone; }
    }
    
    public static class StatusRequest {
        private Logistics.LogisticsStatus status;
        private String currentLocation;
        
        public Logistics.LogisticsStatus getStatus() { return status; }
        public void setStatus(Logistics.LogisticsStatus status) { this.status = status; }
        public String getCurrentLocation() { return currentLocation; }
        public void setCurrentLocation(String currentLocation) { 
            this.currentLocation = currentLocation; 
        }
    }
}
