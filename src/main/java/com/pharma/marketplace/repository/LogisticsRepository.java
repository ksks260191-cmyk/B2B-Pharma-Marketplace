package com.pharma.marketplace.repository;

import com.pharma.marketplace.model.Logistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LogisticsRepository extends JpaRepository<Logistics, Long> {
    Optional<Logistics> findByOrderId(Long orderId);
    Optional<Logistics> findByTrackingNumber(String trackingNumber);
    List<Logistics> findByStatus(Logistics.LogisticsStatus status);
    List<Logistics> findByCarrier(String carrier);
}
