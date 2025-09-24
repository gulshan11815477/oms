package com.spry.oms.service;

import com.spry.oms.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(Order order);
    Optional<Order> getOrderById(Long id);
    List<Order> getAllOrders();
    Order updateOrder(Long id, Order order);
    void deleteOrder(Long id);
    List<Order> getOrdersByCustomerId(Long customerId);
    Order updateOrderStatus(Long orderId, Order.Status status);
    double getTotalOrderValueByCustomerId(Long customerId);
}

