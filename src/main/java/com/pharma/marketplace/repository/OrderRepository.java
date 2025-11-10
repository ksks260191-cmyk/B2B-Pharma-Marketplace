package com.pharma.marketplace.repository;

import com.pharma.marketplace.model.Order;
import com.pharma.marketplace.model.Retailer;
import com.pharma.marketplace.model.Wholesaler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumber(String orderNumber);
    List<Order> findByRetailer(Retailer retailer);
    
    @Query("SELECT DISTINCT o FROM Order o " +
           "LEFT JOIN FETCH o.retailer " +
           "LEFT JOIN FETCH o.wholesaler " +
           "LEFT JOIN FETCH o.orderItems oi " +
           "LEFT JOIN FETCH oi.product " +
           "LEFT JOIN FETCH o.payment " +
           "LEFT JOIN FETCH o.logistics " +
           "WHERE o.retailer.id = :retailerId")
    List<Order> findByRetailerId(@Param("retailerId") Long retailerId);
    
    List<Order> findByWholesaler(Wholesaler wholesaler);
    
    @Query("SELECT DISTINCT o FROM Order o " +
           "LEFT JOIN FETCH o.retailer " +
           "LEFT JOIN FETCH o.wholesaler " +
           "LEFT JOIN FETCH o.orderItems oi " +
           "LEFT JOIN FETCH oi.product " +
           "LEFT JOIN FETCH o.payment " +
           "LEFT JOIN FETCH o.logistics " +
           "WHERE o.wholesaler.id = :wholesalerId")
    List<Order> findByWholesalerId(@Param("wholesalerId") Long wholesalerId);
    
    List<Order> findByStatus(Order.OrderStatus status);
}
