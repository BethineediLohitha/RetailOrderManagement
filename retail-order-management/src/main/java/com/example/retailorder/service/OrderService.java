package com.example.retailorder.service;



import org.springframework.stereotype.Service;


import java.math.BigDecimal;


import com.example.retailorder.dto.OrderRequestDto;
import com.example.retailorder.dto.OrderItemRequestDto;
import com.example.retailorder.exception.ResourceNotFoundException;
import com.example.retailorder.exception.InsufficientStockException;

import com.example.retailorder.model.*;
import com.example.retailorder.repository.*;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));
    }
    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    @Transactional
    public Order createOrder(OrderRequestDto request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        Order order = new Order();
        order.setOrderNumber("ORD-" + System.currentTimeMillis());
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setPaymentMode(request.getPaymentMode());

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequestDto dto : request.getItems()) {

            Product product = productRepository.findById(dto.getProductId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Product not found"));

            if (product.getStockQuantity() < dto.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock for " + product.getName());
            }

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(dto.getQuantity());
            item.setUnitPrice(product.getUnitPrice());

            BigDecimal lineTotal = product.getUnitPrice()
                    .multiply(BigDecimal.valueOf(dto.getQuantity()));

            item.setLineTotal(lineTotal);
            order.addOrderItem(item);

            product.setStockQuantity(
                    product.getStockQuantity() - dto.getQuantity());

            productRepository.save(product);

            total = total.add(lineTotal);
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
    @Transactional
    public Order cancelOrder(Long id) {

        Order order = getOrderById(id);

        // Restore stock
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStockQuantity(
                product.getStockQuantity() + item.getQuantity()
            );
            productRepository.save(product);
        }

        order.setStatus("CANCELLED");

        return orderRepository.save(order);
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }
}