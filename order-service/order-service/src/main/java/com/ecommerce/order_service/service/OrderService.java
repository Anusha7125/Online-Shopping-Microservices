package com.ecommerce.order_service.service;

import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(Order order) {
        order.setStatus("PLACED");
        return repository.save(order);
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order order = getOrderById(id);

        order.setUserId(updatedOrder.getUserId());
        order.setProductId(updatedOrder.getProductId());
        order.setQuantity(updatedOrder.getQuantity());
        order.setTotalPrice(updatedOrder.getTotalPrice());
        order.setStatus(updatedOrder.getStatus());

        return repository.save(order);
    }

    public void deleteOrder(Long id) {
        Order order = getOrderById(id);
        repository.delete(order);
    }
}
