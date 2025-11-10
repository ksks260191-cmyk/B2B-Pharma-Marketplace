package com.pharma.marketplace.repository;

import com.pharma.marketplace.model.Wholesaler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WholesalerRepository extends JpaRepository<Wholesaler, Long> {
    Optional<Wholesaler> findByEmail(String email);
    boolean existsByEmail(String email);
}
