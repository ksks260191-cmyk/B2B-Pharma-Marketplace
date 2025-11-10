package com.pharma.marketplace.config;

import com.pharma.marketplace.model.*;
import com.pharma.marketplace.repository.*;
import com.pharma.marketplace.service.LogisticsService;
import com.pharma.marketplace.service.OrderService;
import com.pharma.marketplace.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final WholesalerRepository wholesalerRepository;
    private final RetailerRepository retailerRepository;
    private final ProductRepository productRepository;
    private final OrderService orderService;
    private final PaymentService paymentService;
    private final LogisticsService logisticsService;
    
    @Override
    public void run(String... args) throws Exception {
        // Skip initialization if data already exists (e.g., from medicine import)
        if (wholesalerRepository.count() == 0) {
            initializeData();
        } else {
            System.out.println("⚠️ Data already exists in database. Skipping initialization.");
            System.out.println("📊 Current stats:");
            System.out.println("   - Wholesalers: " + wholesalerRepository.count());
            System.out.println("   - Retailers: " + retailerRepository.count());
            System.out.println("   - Products: " + productRepository.count());
        }
    }
    
    private void initializeData() {
        // Create Wholesalers
        Wholesaler wholesaler1 = new Wholesaler(
            "MediSupply Wholesale",
            "contact@medisupply.com",
            "+91-9876543210",
            "123 Pharma Street, Mumbai, Maharashtra 400001",
            "WL-2023-001"
        );
        
        Wholesaler wholesaler2 = new Wholesaler(
            "HealthCare Distributors",
            "info@healthcare-dist.com",
            "+91-9876543211",
            "456 Medical Avenue, Delhi 110001",
            "WL-2023-002"
        );
        
        wholesaler1 = wholesalerRepository.save(wholesaler1);
        wholesaler2 = wholesalerRepository.save(wholesaler2);
        
        // Create Retailers
        Retailer retailer1 = new Retailer(
            "City Pharmacy",
            "admin@citypharmacy.com",
            "+91-9876543220",
            "789 Main Road, Bangalore, Karnataka 560001",
            "RT-2023-001"
        );
        
        Retailer retailer2 = new Retailer(
            "Wellness Medical Store",
            "contact@wellness.com",
            "+91-9876543221",
            "321 Health Lane, Pune, Maharashtra 411001",
            "RT-2023-002"
        );
        
        retailer1 = retailerRepository.save(retailer1);
        retailer2 = retailerRepository.save(retailer2);
        
        // Create Products for Wholesaler 1
        Product product1 = new Product(
            "Paracetamol 500mg",
            "Pain reliever and fever reducer",
            "MED-001",
            new BigDecimal("50.00"),
            1000,
            "PharmaCorp Ltd",
            "Pain Relief",
            wholesaler1
        );
        
        Product product2 = new Product(
            "Amoxicillin 250mg",
            "Antibiotic for bacterial infections",
            "MED-002",
            new BigDecimal("120.00"),
            500,
            "BioMed Pharma",
            "Antibiotics",
            wholesaler1
        );
        
        Product product3 = new Product(
            "Vitamin D3 Tablets",
            "Dietary supplement",
            "MED-003",
            new BigDecimal("80.00"),
            750,
            "NutriHealth",
            "Vitamins",
            wholesaler1
        );
        
        // Create Products for Wholesaler 2
        Product product4 = new Product(
            "Insulin Glargine 100IU",
            "Long-acting insulin",
            "MED-004",
            new BigDecimal("850.00"),
            200,
            "DiabetesCare Inc",
            "Diabetes",
            wholesaler2
        );
        
        Product product5 = new Product(
            "Omeprazole 20mg",
            "Proton pump inhibitor for acid reflux",
            "MED-005",
            new BigDecimal("95.00"),
            600,
            "GastroPharma",
            "Gastro",
            wholesaler2
        );
        
        // Additional Products for Wholesaler 1
        Product product6 = new Product(
            "Cetirizine 10mg",
            "Antihistamine for allergies",
            "MED-006",
            new BigDecimal("45.00"),
            900,
            "AllerCare",
            "Allergy",
            wholesaler1
        );
        
        Product product7 = new Product(
            "Ibuprofen 400mg",
            "Anti-inflammatory pain reliever",
            "MED-007",
            new BigDecimal("65.00"),
            800,
            "PharmaCorp Ltd",
            "Pain Relief",
            wholesaler1
        );
        
        Product product8 = new Product(
            "Metformin 500mg",
            "Oral diabetes medication",
            "MED-008",
            new BigDecimal("55.00"),
            650,
            "DiabetesCare Inc",
            "Diabetes",
            wholesaler1
        );
        
        // Additional Products for Wholesaler 2
        Product product9 = new Product(
            "Aspirin 75mg",
            "Blood thinner and pain reliever",
            "MED-009",
            new BigDecimal("35.00"),
            1200,
            "CardioMed",
            "Cardiovascular",
            wholesaler2
        );
        
        Product product10 = new Product(
            "Azithromycin 500mg",
            "Antibiotic for respiratory infections",
            "MED-010",
            new BigDecimal("180.00"),
            400,
            "BioMed Pharma",
            "Antibiotics",
            wholesaler2
        );
        
        productRepository.save(product1);
        productRepository.save(product2);
        productRepository.save(product3);
        productRepository.save(product4);
        productRepository.save(product5);
        productRepository.save(product6);
        productRepository.save(product7);
        productRepository.save(product8);
        productRepository.save(product9);
        productRepository.save(product10);
        
        // Create Sample Orders
        createSampleOrder(retailer1, wholesaler1, product1, product2);
        createSampleOrder(retailer2, wholesaler2, product4, product5);
        createSampleOrder(retailer1, wholesaler2, product9, product10);
        createSampleOrder(retailer2, wholesaler1, product6, product7);
        createSampleOrder(retailer1, wholesaler1, product3, product8);
        
        System.out.println("✅ Sample data initialized successfully!");
        System.out.println("📊 Created:");
        System.out.println("   - 2 Wholesalers");
        System.out.println("   - 2 Retailers");
        System.out.println("   - 10 Products with Stock");
        System.out.println("   - 5 Sample Orders with Payments and Logistics");
    }
    
    private void createSampleOrder(Retailer retailer, Wholesaler wholesaler, 
                                   Product product1, Product product2) {
        try {
            // Create order items
            List<OrderService.OrderItemRequest> items = new ArrayList<>();
            items.add(new OrderService.OrderItemRequest(product1.getId(), 50));
            items.add(new OrderService.OrderItemRequest(product2.getId(), 30));
            
            // Create order
            Order order = orderService.createOrder(
                retailer.getId(),
                wholesaler.getId(),
                items
            );
            
            // Confirm order
            order = orderService.updateOrderStatus(order.getId(), Order.OrderStatus.CONFIRMED);
            
            // Process payment
            paymentService.processPayment(
                order.getId(),
                Payment.PaymentMethod.BANK_TRANSFER
            );
            
            // Create logistics
            Logistics logistics = logisticsService.createLogistics(
                order.getId(),
                "BlueDart Express",
                "MH-01-AB-1234",
                "Rajesh Kumar",
                "+91-9876543230"
            );
            
            // Update logistics to in-transit
            logisticsService.updateLogisticsStatus(
                logistics.getId(),
                Logistics.LogisticsStatus.IN_TRANSIT,
                "En route to destination"
            );
            
        } catch (Exception e) {
            System.err.println("Error creating sample order: " + e.getMessage());
        }
    }
}
