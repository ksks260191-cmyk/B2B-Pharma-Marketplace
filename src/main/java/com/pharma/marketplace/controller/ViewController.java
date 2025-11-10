package com.pharma.marketplace.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ViewController {
    
    @GetMapping("/wholesaler")
    public String wholesalerDashboard() {
        return "wholesaler-dashboard";
    }
    
    @GetMapping("/wholesaler/{id}")
    public String wholesalerDashboardById(@PathVariable Long id, Model model) {
        model.addAttribute("wholesalerId", id);
        return "wholesaler-dashboard";
    }
    
    @GetMapping("/wholesaler/{id}/payments")
    public String wholesalerPayments(@PathVariable Long id, Model model) {
        model.addAttribute("wholesalerId", id);
        return "wholesaler-payments";
    }
    
    @GetMapping("/wholesaler/{id}/logistics")
    public String wholesalerLogistics(@PathVariable Long id, Model model) {
        model.addAttribute("wholesalerId", id);
        return "wholesaler-logistics";
    }
    
    @GetMapping("/wholesaler/{id}/orders")
    public String wholesalerOrders(@PathVariable Long id, Model model) {
        model.addAttribute("wholesalerId", id);
        return "wholesaler-orders";
    }
    
    @GetMapping("/retailer")
    public String retailerDashboard() {
        return "retailer-dashboard";
    }
    
    @GetMapping("/retailer/{id}")
    public String retailerDashboardById(@PathVariable Long id, Model model) {
        model.addAttribute("retailerId", id);
        return "retailer-dashboard";
    }
    
    @GetMapping("/retailer/{id}/orders")
    public String retailerOrders(@PathVariable Long id, Model model) {
        model.addAttribute("retailerId", id);
        return "retailer-orders";
    }
}
