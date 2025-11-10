package com.pharma.marketplace.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pharma.marketplace.model.Product;
import com.pharma.marketplace.model.Wholesaler;
import com.pharma.marketplace.repository.ProductRepository;
import com.pharma.marketplace.repository.WholesalerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.File;
import java.math.BigDecimal;
import java.util.Random;

@Component
@Profile("load-medicines")
@RequiredArgsConstructor
public class MedicineDataLoader implements CommandLineRunner {
    
    private final ProductRepository productRepository;
    private final WholesalerRepository wholesalerRepository;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting medicine data import...");
        
        // Get wholesalers
        var wholesalers = wholesalerRepository.findAll();
        if (wholesalers.isEmpty()) {
            System.out.println("No wholesalers found. Please run the application normally first to initialize wholesalers.");
            return;
        }
        
        // Load JSON file
        ObjectMapper mapper = new ObjectMapper();
        File jsonFile = new File("indian_medicine_data.json");
        
        if (!jsonFile.exists()) {
            System.out.println("File not found: indian_medicine_data.json");
            return;
        }
        
        JsonNode rootNode = mapper.readTree(jsonFile);
        
        int totalCount = 0;
        int successCount = 0;
        int skipCount = 0;
        int errorCount = 0;
        Random random = new Random();
        
        // Limit to 2000 medicines for reasonable database size
        final int MAX_MEDICINES = 2000;
        
        System.out.println("Total medicines in file: " + rootNode.size());
        System.out.println("Will import maximum: " + MAX_MEDICINES + " medicines");
        
        for (JsonNode medicineNode : rootNode) {
            totalCount++;
            
            // Stop if we've imported enough
            if (successCount >= MAX_MEDICINES) {
                System.out.println("\nReached maximum limit of " + MAX_MEDICINES + " medicines. Stopping import.");
                break;
            }
            
            try {
                // Skip discontinued medicines
                String isDiscontinued = medicineNode.get("Is_discontinued").asText();
                if ("TRUE".equalsIgnoreCase(isDiscontinued)) {
                    skipCount++;
                    continue;
                }
                
                String name = medicineNode.get("name").asText();
                String priceStr = medicineNode.get("price(₹)").asText();
                String manufacturer = medicineNode.get("manufacturer_name").asText().trim();
                String packSize = medicineNode.get("pack_size_label").asText();
                String composition1 = medicineNode.has("short_composition1") ? 
                    medicineNode.get("short_composition1").asText().trim() : "";
                String composition2 = medicineNode.has("short_composition2") ? 
                    medicineNode.get("short_composition2").asText().trim() : "";
                
                // Create description
                String description = packSize;
                if (!composition1.isEmpty()) {
                    description += " - " + composition1;
                }
                if (!composition2.isEmpty()) {
                    description += " + " + composition2;
                }
                
                // Parse price
                BigDecimal price;
                try {
                    price = new BigDecimal(priceStr);
                } catch (Exception e) {
                    price = BigDecimal.valueOf(100.00); // Default price
                }
                
                // Generate SKU
                String sku = "MED-" + String.format("%06d", totalCount);
                
                // Random stock between 50 and 500
                int stockCount = 50 + random.nextInt(451);
                
                // Determine category based on composition/name
                String category = determineCategory(name, composition1, composition2);
                
                // Randomly assign to a wholesaler
                Wholesaler wholesaler = wholesalers.get(random.nextInt(wholesalers.size()));
                
                // Check if product with this SKU already exists
                if (productRepository.findBySku(sku).isPresent()) {
                    skipCount++;
                    continue;
                }
                
                // Create product
                Product product = new Product(
                    name,
                    description,
                    sku,
                    price,
                    stockCount,
                    manufacturer,
                    category,
                    wholesaler
                );
                
                productRepository.save(product);
                successCount++;
                
                // Print progress every 100 records
                if (successCount % 100 == 0) {
                    System.out.println("Progress: " + successCount + " medicines imported...");
                }
                
            } catch (Exception e) {
                errorCount++;
                if (errorCount <= 10) {
                    System.err.println("Error processing medicine at index " + totalCount + ": " + e.getMessage());
                }
            }
        }
        
        System.out.println("\n=== Import Complete ===");
        System.out.println("Total Processed: " + totalCount);
        System.out.println("Successfully Imported: " + successCount);
        System.out.println("Skipped (discontinued/duplicates): " + skipCount);
        System.out.println("Errors: " + errorCount);
    }
    
    private String determineCategory(String name, String comp1, String comp2) {
        String combined = (name + " " + comp1 + " " + comp2).toLowerCase();
        
        if (combined.contains("antibiotic") || combined.contains("amoxycillin") || 
            combined.contains("azithromycin") || combined.contains("ciprofloxacin")) {
            return "Antibiotics";
        }
        if (combined.contains("pain") || combined.contains("paracetamol") || 
            combined.contains("ibuprofen") || combined.contains("diclofenac")) {
            return "Pain Relief";
        }
        if (combined.contains("vitamin") || combined.contains("calcium") || 
            combined.contains("supplement")) {
            return "Vitamins & Supplements";
        }
        if (combined.contains("insulin") || combined.contains("metformin") || 
            combined.contains("diabetes")) {
            return "Diabetes";
        }
        if (combined.contains("heart") || combined.contains("cardiac") || 
            combined.contains("blood pressure") || combined.contains("atenolol")) {
            return "Cardiovascular";
        }
        if (combined.contains("stomach") || combined.contains("gastro") || 
            combined.contains("omeprazole") || combined.contains("antacid")) {
            return "Gastro";
        }
        if (combined.contains("cough") || combined.contains("cold") || 
            combined.contains("respiratory")) {
            return "Respiratory";
        }
        if (combined.contains("allergy") || combined.contains("antihistamine") || 
            combined.contains("cetirizine")) {
            return "Allergy";
        }
        
        return "General Medicine";
    }
}
