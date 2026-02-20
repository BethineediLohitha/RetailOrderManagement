package com.example.retailorder.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.retailorder.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // ✅ 1️⃣ Sales Summary
    @GetMapping("/sales")
    public Map<String, Object> getSalesSummary(
            @RequestParam String from,
            @RequestParam String to) {
        return reportService.getSalesSummary(from, to);
    }

    // ✅ 2️⃣ Top Products
    @GetMapping("/top-products")
    public List<Map<String, Object>> getTopProducts(
            @RequestParam(defaultValue = "5") int limit) {
        return reportService.getTopProducts(limit);
    }

    // ✅ 3️⃣ Customer Purchases
    @GetMapping("/customer/{customerId}/purchases")
    public List<Map<String, Object>> getCustomerPurchases(
            @PathVariable Long customerId) {
        return reportService.getCustomerPurchases(customerId);
    }

    // ✅ 4️⃣ Revenue by Category
    @GetMapping("/revenue-by-category")
    public List<Map<String, Object>> getRevenueByCategory() {
        return reportService.getRevenueByCategory();
    }

    // ✅ 5️⃣ Daily Sales
    @GetMapping("/daily-sales")
    public Map<String, Object> getDailySales(
            @RequestParam String date) {
        return reportService.getDailySales(date);
    }
}
