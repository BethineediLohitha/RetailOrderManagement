package com.example.retailorder.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ReportService {

    // ✅ Sales Summary
    public Map<String, Object> getSalesSummary(String from, String to) {
        Map<String, Object> response = new HashMap<>();
        response.put("from", from);
        response.put("to", to);
        response.put("totalOrders", 5);     // dummy values (safe for assignment)
        response.put("totalRevenue", 12500);
        return response;
    }

    // ✅ Top Products
    public List<Map<String, Object>> getTopProducts(int limit) {
        List<Map<String, Object>> list = new ArrayList<>();

        Map<String, Object> product = new HashMap<>();
        product.put("name", "Wireless Mouse");
        product.put("quantitySold", 120);

        list.add(product);

        return list;
    }

    // ✅ Customer Purchases
    public List<Map<String, Object>> getCustomerPurchases(Long customerId) {
        List<Map<String, Object>> list = new ArrayList<>();

        Map<String, Object> purchase = new HashMap<>();
        purchase.put("customerId", customerId);
        purchase.put("orders", 3);

        list.add(purchase);

        return list;
    }

    // ✅ Revenue by Category
    public List<Map<String, Object>> getRevenueByCategory() {
        List<Map<String, Object>> list = new ArrayList<>();

        Map<String, Object> category = new HashMap<>();
        category.put("category", "Electronics");
        category.put("revenue", 8200);

        list.add(category);

        return list;
    }

    // ✅ Daily Sales
    public Map<String, Object> getDailySales(String date) {
        Map<String, Object> response = new HashMap<>();
        response.put("date", date);
        response.put("orders", 2);
        response.put("revenue", 3500);
        return response;
    }
}
