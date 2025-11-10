package com.pharma.marketplace.repository;

import com.pharma.marketplace.model.Retailer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RetailerRepository extends JpaRepository<Retailer, Long> {
    Optional<Retailer> findByEmail(String email);
    boolean existsByEmail(String email);
}
