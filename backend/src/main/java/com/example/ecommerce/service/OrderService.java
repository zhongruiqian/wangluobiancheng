
package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderCreateDTO;
import com.example.ecommerce.entity.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderCreateDTO dto);
    Order getOrderById(Long id);
    Order getOrderByOrderNo(String orderNo);
    List<Order> getOrdersByUserId(Long userId);
    void updateOrderStatus(Long id, Integer status);
    void deleteOrder(Long id);
}
