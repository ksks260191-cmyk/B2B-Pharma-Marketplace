package com.pharma.marketplace.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "logistics")
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Logistics {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;
    
    @Column(nullable = false, unique = true)
    private String trackingNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LogisticsStatus status;
    
    private String carrier;
    
    private String vehicleNumber;
    
    private String driverName;
    
    private String driverPhone;
    
    @Column(nullable = false)
    private LocalDateTime dispatchDate;
    
    private LocalDateTime estimatedDeliveryDate;
    
    private LocalDateTime actualDeliveryDate;
    
    private String pickupAddress;
    
    private String deliveryAddress;
    
    private String currentLocation;
    
    public enum LogisticsStatus {
        PENDING, PICKED_UP, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED, RETURNED, CANCELLED
    }
    
    public Logistics(Order order, String trackingNumber, String carrier, 
                     LocalDateTime estimatedDeliveryDate) {
        this.order = order;
        this.trackingNumber = trackingNumber;
        this.carrier = carrier;
        this.status = LogisticsStatus.PENDING;
        this.dispatchDate = LocalDateTime.now();
        this.estimatedDeliveryDate = estimatedDeliveryDate;
    }
}
